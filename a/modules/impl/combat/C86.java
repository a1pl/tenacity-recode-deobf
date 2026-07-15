package a.modules.impl.combat;

import java.awt.Color;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.block.material.Material;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldSettings;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C86 extends C72 {
   public static EntityLivingBase target;
   public static boolean blocking;
   public static boolean attacking;
   private static final int f462 = 1;
   private List<EntityLivingBase> f463;
   private final C311 f464;
   private int f465;
   private long f466;
   private float f467;
   private float f468;
   private float[] f469;
   private final C135 f470;
   private final C311 f471;
   private float f472;
   private float f473;
   private float f474;
   private float f475;
   private float f476;
   private float f477;
   public final C52 auraMode;
   public final C295 raycast;
   public final C60 switchDelay;
   public final C60 attackRange;
   public final C295 watchdogKeepSprint;
   public final C295 disableKeepSprintOnKB;
   public final C52 autoBlockMode;
   public final C60 autoBlockCPS;
   public final C52 rotation;
   public final C60 rotationSpeed;
   public final C295 gcdFix;
   public final C52 bodyPart;
   public final C52 noiseMode;
   private static final float f478 = 0.08F;
   private static final float f479 = 0.02F;
   private static final float f480 = 1.2F;
   private static final float f481 = 0.75F;
   public final C60 minCPS;
   public final C60 maxCPS;
   public final C52 critMode;
   public final C295 criticalSprint;
   public final C295 advanced;
   public final C295 throughWalls;
   public final C295 monsters;
   public final C295 animals;
   public final C295 invisible;
   public final C214 targets;
   public final C295 esp;
   private final C411 f482;
   private final C52 f483;
   private final C148 f484;
   private EntityLivingBase f485;
   private static int f486;
   private transient int f487;
   private static byte[] f488 = m323();
   private static String[] f489 = new String[15];

   public C86() {
      C16 var3 = C16.COMBAT;
      super("KillAura", var3, "illAura, ported faithfully to 1.8.9");
      int var351 = 485591054;
      this.f487 = 1226225683 ^ f486;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var351)) {
            case 135523178:
               var351 = 1799850572;
            case 1545345277:
               var351 = 1546430813 ^ var351;
               ArrayList var64 = new ArrayList();
               this.f463 = var64;
               var351 = 2011018195 ^ var351;
               C311 var65 = new C311();
               this.f464 = var65;
               var351 = 715589682 ^ var351;
               float[] var67 = new float[2];
               this.f469 = var67;
               var351 = 651866400 ^ var351;
               C135 var68 = new C135();
               this.f470 = var68;
               var351 = 624817276 ^ var351;
               C311 var69 = new C311();
               this.f471 = var69;
               var351 = 1133100777 ^ var351;
               String[] var262 = new String[]{"Single", "Switch"};
               C52 var70 = new C52("Attack Mode", "Single", var262);
               this.auraMode = var70;
               var351 = 940807412 ^ var351;
               C295 var71 = new C295("RayCast", false);
               this.raycast = var71;
               var351 = 1821493644 ^ var351;
               C60 var72 = new C60("Switch Delay", 200.0, 5000.0, 0.0, 1.0);
               this.switchDelay = var72;
               var351 = 1400784048 ^ var351;
               C60 var73 = new C60("Range", 3.0, 6.0, 0.0, 0.1);
               this.attackRange = var73;
               var351 = 1901847644 ^ var351;
               C295 var74 = new C295("Keep Sprint", false);
               this.watchdogKeepSprint = var74;
               var351 = 1786790067 ^ var351;
               C295 var75 = new C295("Disable Keep Sprint on KB", true);
               this.disableKeepSprintOnKB = var75;
               var351 = 842667880 ^ var351;
               String[] var264 = new String[]{"None", "Vanilla", "Hypixel 2", "Watchdog", "Watchdog2", "Fake"};
               C52 var76 = new C52("Auto Block", "Fake", var264);
               this.autoBlockMode = var76;
               var351 = 514714332 ^ var351;
               C60 var77 = new C60("AutoBlock CPS", 8.0, 10.0, 1.0, 0.5);
               this.autoBlockCPS = var77;
               var351 = 1822312502 ^ var351;
               String[] var266 = new String[]{"None", "Silent"};
               C52 var78 = new C52("Rotations", "Silent", var266);
               this.rotation = var78;
               var351 = 1896276230 ^ var351;
               C60 var79 = new C60("Rotation Speed", 120.0, 180.0, 1.0, 1.0);
               this.rotationSpeed = var79;
               var351 = 1265358292 ^ var351;
               C295 var80 = new C295("GCD Fix", true);
               this.gcdFix = var80;
               var351 = 832073415 ^ var351;
               String[] var268 = new String[]{"Head", "Body"};
               C52 var81 = new C52("Rotation Target", "Head", var268);
               this.bodyPart = var81;
               var351 = 1589763331 ^ var351;
               String[] var270 = new String[]{"Off", "Snap", "MouseSim"};
               C52 var82 = new C52("Noise Mode", "MouseSim", var270);
               this.noiseMode = var82;
               var351 = 1894256467 ^ var351;
               C60 var83 = new C60("Min CPS", 10.0, 20.0, 0.0, 1.0);
               this.minCPS = var83;
               var351 = 1869732137 ^ var351;
               C60 var84 = new C60("Max CPS", 20.0, 20.0, 0.0, 1.0);
               this.maxCPS = var84;
               var351 = 231705071 ^ var351;
               String[] var272 = new String[]{"Off", "Normal", "Force"};
               C52 var85 = new C52("Wait for Crit", "Off", var272);
               this.critMode = var85;
               var351 = 1991081536 ^ var351;
               C295 var86 = new C295("Critical Sprint", false);
               this.criticalSprint = var86;
               var351 = 280880257 ^ var351;
               C295 var87 = new C295("Advanced", false);
               this.advanced = var87;
               var351 = 1559372257 ^ var351;
               C295 var88 = new C295("Through walls", true);
               this.throughWalls = var88;
               var351 = 1388672904 ^ var351;
               C295 var89 = new C295("Mobs", true);
               this.monsters = var89;
               var351 = 1552481761 ^ var351;
               C295 var90 = new C295("Animals", false);
               this.animals = var90;
               var351 = 802391326 ^ var351;
               C295 var91 = new C295("Invisibles", false);
               this.invisible = var91;
               var351 = 1984611803 ^ var351;
               C295[] var211 = new C295[3];
               C295 var306 = this.monsters;
               var211[0] = var306;
               C295 var308 = this.animals;
               var211[1] = var308;
               C295 var310 = this.invisible;
               var211[2] = var310;
               C214 var92 = new C214("Targets", var211);
               this.targets = var92;
               var351 = 1715018350 ^ var351;
               C295 var93 = new C295("ESP", true);
               this.esp = var93;
               var351 = 739185273 ^ var351;
               C411 var94 = new C411();
               this.f482 = var94;
               var351 = 1185129394 ^ var351;
               C411 var96 = this.f482;
               String[] var158 = new String[0];
               C52 var97 = var96.createModeSetting("ESP Color Mode", var158);
               this.f483 = var97;
               var351 = 1454942507 ^ var351;
               C324 var98 = new C324(300, 1.0);
               this.f484 = var98;
               var351 = 1165019891 ^ var351;
               C60 var44 = this.switchDelay;
               C52 var100 = this.auraMode;
               Predicate var122 = var0 -> {
                  int var6 = 1110307802;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 292527826) {
                     var6 = 1963343453;
                     String var2 = orwygkobzl(m330(), var6);
                     return var0.is(var2);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 292527826) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2124229536
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1473121557
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1896857453
                     );

                     throw new RuntimeException();
                  }
               };
               var44.addParent(var100, var122);
               var351 = 809603008 ^ var351;
               C295 var46 = this.disableKeepSprintOnKB;
               C295 var102 = this.watchdogKeepSprint;
               Predicate var123 = C381.BOOLEAN_CONDITION;
               var46.addParent(var102, var123);
               var351 = 1192091760 ^ var351;
               C60 var48 = this.autoBlockCPS;
               C52 var104 = this.autoBlockMode;
               Predicate var124 = var0 -> {
                  int var13;
                  label147: {
                     label146: {
                        label155: {
                           var13 = 1142581578;
                           label143:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 550718034) {
                              var13 = 2142313949;
                              String var2 = orwygkobzl(m327(), var13);
                              if (!var0.is(var2)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -41357589) {
                                    break label146;
                                 }

                                 var13 = 487969933;
                                 String var9 = orwygkobzl(m328(), var13);
                                 if (!var0.is(var9)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -391207832) {
                                       break label147;
                                    }

                                    var13 = 816943461;
                                    String var10 = orwygkobzl(m329(), var13);
                                    if (!var0.is(var10)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -2054386903) {
                                          break label155;
                                       }

                                       var13 = 1151196961;
                                       byte var8 = 1;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 619641098) {
                                          break label146;
                                       }

                                       var13 = 1078433146;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 210432475) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var14) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                                             case 37530578:
                                                var13 = m347(var13, 2032867595);
                                                break;
                                             case 663327859:
                                                var13 = m347(var13, 1570619135);
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -882613367) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                                                case 223780053:
                                                   return (boolean)var8;
                                                case 256010614:
                                                   int var17 = 88852277 ^ var13;
                                                   return (boolean)var8;
                                                case 984642063:
                                                   break;
                                                case 1834785696:
                                                default:
                                                   break label146;
                                             }
                                          }
                                       }
                                       break label143;
                                    }

                                    var13 = 1250059488;
                                 } else {
                                    label111:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                                          case 140138180:
                                             var13 = 1250059488;
                                             break label111;
                                          case 1152511077:
                                          default:
                                             break label147;
                                          case 1233684340:
                                             break;
                                          case 1975336052:
                                             break label111;
                                       }
                                    }
                                 }
                              } else {
                                 label134:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                                       case 124212845:
                                          var13 = 1250059488;
                                       case 1064101627:
                                          break label134;
                                       case 1596577530:
                                       default:
                                          break label155;
                                       case 2040527902:
                                    }
                                 }
                              }

                              byte var25 = (byte)(1250059488 ^ var13);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1410541314) {
                                 int var24 = 1990537124 ^ var13;
                                 return (boolean)var25;
                              }
                              break label146;
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 550718034) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (544739830 ^ var13)) {
                                 int var10000x = 2016257768 ^ var13;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -882613367 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1860889196 ^ var13)
                                    )
                                  {
                                    var10000x = 1727907606 ^ var13;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -2054386903) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1445983287 ^ var13)) {
                              int var18 = 203020502 ^ var13;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -516269535 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1176847545 ^ var13)) {
                                 var18 = 1352942722 ^ var13;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 619641098) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1660055285 ^ var13)) {
                           int var20 = 575209881 ^ var13;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1410541314 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (2118794441 ^ var13)) {
                              var20 = 536412726 ^ var13;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -41357589 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (991640569 ^ var13)) {
                                 var20 = 920287016 ^ var13;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 37530578 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (942370855 ^ var13)) {
                                    var20 = 1020235972 ^ var13;
                                    throw new IOException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 663327859) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 368364175
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -391207832
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 654547916
                  );

                  throw new IllegalAccessException("double");
               };
               var48.addParent(var104, var124);
               var351 = 2134007319 ^ var351;
               C52 var50 = this.bodyPart;
               C52 var106 = this.rotation;
               Predicate var125 = var0 -> {
                  int var7 = 1399801079;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1686493254) {
                     var7 = 989095474;
                     String var2 = orwygkobzl(m326(), var7);
                     if (!var0.is(var2)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -677170799) {
                           var7 = 1564684621;
                           byte var18 = 1;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -367424918) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 671967674) {
                                 }
                              } while (
                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 825252373
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -367424918
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 491666938
                              );

                              throw new IllegalAccessException("double");
                           }

                           var7 = m347(var7, 1865743049);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7) != 29894712) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var8) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var7)) {
                                 case -1816241119:
                                    var7 = m347(var7, 1039097332);
                                    break;
                                 case 671967674:
                                    var7 = m347(var7, 1251556167);
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 2093265792) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 2093265792) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != (1761259696 ^ var7));

                                 int var17 = 15134062 ^ var7;
                                 throw new IllegalAccessException("double");
                              }

                              int var16 = 1523075408 ^ var7;
                              return (boolean)var18;
                           }
                        }
                     } else {
                        label103: {
                           label94:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
                                 case 37338356:
                                    var7 = 1298183214;
                                    break label94;
                                 case 1619329054:
                                 default:
                                    break label103;
                                 case 1722893477:
                                    break label94;
                                 case 2031685257:
                              }
                           }

                           byte var4 = (byte)(1298183214 ^ var7);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1795531122) {
                              int var10000x = 405826318 ^ var7;
                              return (boolean)var4;
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1816241119) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (49832255 ^ var7)) {
                        int var12 = 756876185 ^ var7;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1795531122 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (736697231 ^ var7)) {
                           var12 = 901688585 ^ var7;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1686493254 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (987268627 ^ var7)) {
                              var12 = 1491497765 ^ var7;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -677170799 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1843575934 ^ var7)) {
                                 var12 = 700887349 ^ var7;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               };
               var50.addParent(var106, var125);
               var351 = 85242674 ^ var351;
               C60 var52 = this.rotationSpeed;
               C52 var108 = this.rotation;
               Predicate var126 = var0 -> {
                  int var7 = 978815633;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -759409527) {
                     var7 = 517490912;
                     String var2 = orwygkobzl(m325(), var7);
                     if (!var0.is(var2)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -155040000) {
                           var7 = 65902762;
                           byte var19 = 1;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 527222096) {
                              var7 = 1918330393;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7) != 227092359) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var8) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var7)) {
                                    case -1833226037:
                                       var7 = m347(var7, 1208760078);
                                       break;
                                    case 1406890689:
                                       var7 = m347(var7, 270548815);
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -757430087) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -757430087) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != (475200534 ^ var7));

                                    int var18 = 929952163 ^ var7;
                                    throw new IOException("double");
                                 }

                                 m347(var7, 1686046516);
                                 return (boolean)var19;
                              }
                           }
                        }
                     } else {
                        label99: {
                           label91:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
                                 case 197333994:
                                    var7 = 521632145;
                                    break label91;
                                 case 406997295:
                                 default:
                                    break label99;
                                 case 448120907:
                                    break label91;
                                 case 896669699:
                              }
                           }

                           byte var4 = (byte)(521632145 ^ var7);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -121910136) {
                              int var10000x = 1093873586 ^ var7;
                              return (boolean)var4;
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -249384678) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1327218425 ^ var7)) {
                        int var11 = 376922037 ^ var7;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -121910136 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1980822644 ^ var7)) {
                           var11 = 1544575458 ^ var7;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1406890689 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1040020919 ^ var7)) {
                              var11 = 105335034 ^ var7;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1833226037 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (747828206 ^ var7)) {
                                 var11 = 1629673235 ^ var7;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 527222096 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1080880158 ^ var7)) {
                                    var11 = 19859920 ^ var7;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -759409527 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (406098551 ^ var7)) {
                                       var11 = 821325786 ^ var7;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -155040000
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1830738449 ^ var7)) {
                                          var11 = 332759919 ^ var7;
                                          throw new IllegalAccessException();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               };
               var52.addParent(var108, var126);
               var351 = 1361800593 ^ var351;
               C52 var54 = this.noiseMode;
               C52 var110 = this.rotation;
               Predicate var127 = var0 -> {
                  int var7;
                  label91: {
                     var7 = 418637559;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -945866824) {
                        var7 = 1348088918;
                        String var2 = orwygkobzl(m324(), var7);
                        if (!var0.is(var2)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -2100190542) {
                              var7 = 472450339;
                              byte var4 = 1;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -515364584) {
                                 var7 = 87642520;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7) != 82164039) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var8) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var7)) {
                                       case 472442153:
                                          var7 = m347(var7, 925443770);
                                          break;
                                       case 701140160:
                                          var7 = 346831391;
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1520316168) {
                                    m347(var7, 1585322674);
                                    return (boolean)var4;
                                 }
                              }
                              break label91;
                           }
                        } else {
                           label87:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
                                 case 195990844:
                                    var7 = 1930003677;
                                 case 907361084:
                                    break label87;
                                 case 1668804714:
                                    break;
                                 case 1735530593:
                                 default:
                                    break label91;
                              }
                           }

                           byte var18 = (byte)(1930003677 ^ var7);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1739839765) {
                              int var17 = 970695792 ^ var7;
                              return (boolean)var18;
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -945866824) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1145208556 ^ var7)) {
                           int var12 = 1661039042 ^ var7;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1739839765 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (503405986 ^ var7)) {
                              var12 = 1063643108 ^ var7;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 472442153 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1508212530 ^ var7)) {
                                 var12 = 1878518248 ^ var7;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1452344682 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (301791279 ^ var7)) {
                                    var12 = 2116501449 ^ var7;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -2100190542 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (119468176 ^ var7)
                                       )
                                     {
                                       var12 = 2280007 ^ var7;
                                       throw new IllegalAccessException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -515364584) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1855938720 ^ var7)) {
                        int var10000x = 407912104 ^ var7;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 701140160 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1622393428 ^ var7)) {
                           var10000x = 1692150972 ^ var7;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1520316168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (179244974 ^ var7)) {
                              var10000x = 248642593 ^ var7;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               };
               var54.addParent(var110, var127);
               var351 = 1526235767 ^ var351;
               C295 var56 = this.gcdFix;
               C295 var112 = this.advanced;
               Predicate var129 = var1 -> {
                  int var9;
                  label132: {
                     var9 = 258135910;
                     label101:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2065087280) {
                        var9 = 307007479;
                        if (var1.isEnabled()) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1838907464) {
                              break label132;
                           }

                           var9 = 422237630;
                           if (this.m311()) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -917066256) {
                                 break label132;
                              }

                              var9 = 1172976337;
                              byte var6 = 1;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 793876106) {
                                 break label132;
                              }

                              label115:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                                    case 125142942:
                                       var9 = 1647493372;
                                       break label115;
                                    case 590873640:
                                       break;
                                    case 984271113:
                                    default:
                                       break label132;
                                    case 1361318201:
                                       break label115;
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 239220698) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var10) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
                                    case -1942593541:
                                       var9 ^= 563475381;
                                       break;
                                    case 295045091:
                                       var9 = m347(var9, 841087158);
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -2137406894) {
                                 break label132;
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                                    case 187002140:
                                       int var12 = 1811430184 ^ var9;
                                       return (boolean)var6;
                                    case 717312902:
                                    default:
                                       break label101;
                                    case 1678845593:
                                       break;
                                    case 1707521191:
                                       return (boolean)var6;
                                 }
                              }
                           }

                           var9 = 353092398;
                        } else {
                           label98:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                                 case 57951394:
                                    var9 = 353092398;
                                    break label98;
                                 case 61482195:
                                 default:
                                    break label132;
                                 case 132780696:
                                    break label98;
                                 case 1510923798:
                              }
                           }
                        }

                        byte var21 = (byte)(353092398 ^ var9);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1470228112) {
                           int var20 = 786481228 ^ var9;
                           return (boolean)var21;
                        }
                        break label132;
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -547874031) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (18434742 ^ var9)) {
                           int var10000x = 822437760 ^ var9;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2065087280 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (123864748 ^ var9)) {
                              var10000x = 733323304 ^ var9;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1470228112) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1897465239 ^ var9)) {
                        int var13 = 928299352 ^ var9;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1942593541 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (382793295 ^ var9)) {
                           var13 = 2046365537 ^ var9;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 295045091 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (803720441 ^ var9)) {
                              var13 = 2113488117 ^ var9;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -2137406894 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1251164084 ^ var9)) {
                                 var13 = 137603114 ^ var9;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 793876106 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1599082498 ^ var9)) {
                                    var13 = 1815774878 ^ var9;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -917066256 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1889339030 ^ var9)
                                       )
                                     {
                                       var13 = 1384523089 ^ var9;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1838907464
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1105344172 ^ var9)) {
                                          var13 = 1419375209 ^ var9;
                                          throw new IllegalAccessException();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               };
               var56.addParent(var112, var129);
               var351 = 747635747 ^ var351;
               C52 var58 = this.critMode;
               C295 var114 = this.advanced;
               Predicate var130 = C381.BOOLEAN_CONDITION;
               var58.addParent(var114, var130);
               var351 = 1793497100 ^ var351;
               C295 var60 = this.criticalSprint;
               C295 var116 = this.advanced;
               Predicate var131 = C381.BOOLEAN_CONDITION;
               var60.addParent(var116, var131);
               var351 = 1470869778 ^ var351;
               C52 var62 = this.f483;
               C295 var118 = this.esp;
               Predicate var132 = C381.BOOLEAN_CONDITION;
               var62.addParent(var118, var132);
               var351 = 179817763 ^ var351;
               C41[] var120 = new C41[23];
               C52 var216 = this.auraMode;
               var120[0] = var216;
               C60 var218 = this.switchDelay;
               var120[1] = var218;
               C52 var220 = this.autoBlockMode;
               var120[2] = var220;
               C52 var222 = this.bodyPart;
               var120[3] = var222;
               C60 var224 = this.minCPS;
               var120[4] = var224;
               C60 var226 = this.maxCPS;
               var120[5] = var226;
               C60 var228 = this.autoBlockCPS;
               var120[6] = var228;
               C52 var230 = this.rotation;
               var120[7] = var230;
               C60 var232 = this.rotationSpeed;
               var120[8] = var232;
               C60 var234 = this.attackRange;
               var120[9] = var234;
               C52 var236 = this.noiseMode;
               var120[10] = var236;
               C295 var238 = this.watchdogKeepSprint;
               var120[11] = var238;
               C295 var240 = this.disableKeepSprintOnKB;
               var120[12] = var240;
               C295 var242 = this.esp;
               var120[13] = var242;
               C52 var244 = this.f483;
               var120[14] = var244;
               C411 var246 = this.f482;
               var351 = 1316367095 ^ var351;
               C96 var247 = var246.getColorSetting();
               var120[15] = var247;
               C295 var249 = this.raycast;
               var120[16] = var249;
               C295 var251 = this.throughWalls;
               var120[17] = var251;
               C214 var253 = this.targets;
               var120[18] = var253;
               C295 var255 = this.advanced;
               var120[19] = var255;
               C295 var257 = this.gcdFix;
               var120[20] = var257;
               C52 var259 = this.critMode;
               var120[21] = var259;
               C295 var261 = this.criticalSprint;
               var120[22] = var261;
               var351 = 2116725213 ^ var351;
               this.addSettings(var120);
               int var10000 = 1016285383 ^ var351;
               return;
            case 1088534286:
               break;
            case 2040036721:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   @Override
   public void onEnable() {
      int var22 = 1548873039;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -493917574) {
         var22 = 1156136251;
         super.onEnable();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 659155418) {
            var22 = 1792430204;
            target = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1454539747) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1454539747) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1033689625);

               throw new IOException("double");
            }

            var22 = 620061238;
            blocking = false;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 665522609) {
               var22 = 1862532526;
               attacking = false;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2015358323) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2015358323) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1678275704);

                  throw new RuntimeException("double");
               }

               var22 = 1657694312;
               this.f466 = 0L;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 376652611) {
                  var22 = 1345959467;
                  this.f470.reset();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2117226150) {
                     var22 = 1374171648;
                     if (mc.thePlayer == null) {
                        m347(var22, 2068468754);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1891528702) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1891528702) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1608784498);

                        throw new IllegalAccessException("double");
                     }

                     var22 = 1514294048;
                     float var16 = mc.thePlayer.rotationYaw;
                     this.f467 = var16;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -770549502) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -770549502) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 389391470);

                        throw new IllegalAccessException("double");
                     }

                     var22 = 1976365982;
                     float var19 = mc.thePlayer.rotationPitch;
                     this.f468 = var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1368941325) {
                        return;
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 376652611) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (843683590 ^ var22)) {
            int var10000 = 267469943 ^ var22;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 665522609 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (946072598 ^ var22)) {
               var10000 = 1622371268 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1368941325 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1773428814 ^ var22)) {
                  var10000 = 413994808 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2117226150 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1020378076 ^ var22)) {
                     var10000 = 1129963322 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 659155418 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2048062437 ^ var22)) {
                        var10000 = 825747045 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -493917574 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1623079841 ^ var22)) {
                           var10000 = 1609836056 ^ var22;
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
   public void onDisable() {
      int var13 = 437546696;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -794593728) {
         var13 = 1189056308;
         super.onDisable();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 922515874) {
            var13 = 171373702;
            this.f470.reset();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1370989616) {
               var13 = 1697355870;
               target = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 693945075) {
                  var13 = 1395758188;
                  this.f485 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1718836382) {
                     var13 = 2000066341;
                     blocking = false;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1179338453) {
                        var13 = 352511497;
                        attacking = false;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1474875320) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1474875320) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 79467632);

                           throw new RuntimeException("double");
                        }

                        var13 = 804917507;
                        this.setSuffix(null);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 2144372761) {
                           return;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1718836382) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1481224706 ^ var13)) {
                        int var20 = 126558247 ^ var13;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 2144372761 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1624034438 ^ var13)) {
                           var20 = 2000610830 ^ var13;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1179338453 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1838888705 ^ var13)) {
                              var20 = 712136342 ^ var13;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -619548696) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1619093605 ^ var13)) {
                  int var10000 = 482459757 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1370989616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (921444866 ^ var13)) {
                     var10000 = 351964963 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 693945075 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (923381628 ^ var13)) {
                        var10000 = 1925884362 ^ var13;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 922515874) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 2058662879);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -794593728) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1000738351);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var12 = 1096959696;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 185742978) {
         label89: {
            var12 = 475670610;
            if (this.isEnabled()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -489602416) {
                  var12 = 2085151180;
                  if (mc.thePlayer == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -498659741) {
                        return;
                     }
                     break label89;
                  }

                  var12 = 865726674;
                  if (!var1.isPost()) {
                     m347(var12, 1810934681);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1664121199) {
                     break label89;
                  }

                  var12 = 1584624773;
                  this.f470.tickPostHeal();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -207903702) {
                     return;
                  }
               }
            } else {
               label75:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                     case 116306500:
                     case 1392069724:
                        return;
                     case 506125259:
                     default:
                        break label75;
                     case 780736458:
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1018504614) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1657191891 ^ var12)) {
                  int var10000 = 1996638019 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 118978170 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (842458853 ^ var12)) {
                     var10000 = 861708098 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -489602416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (697346619 ^ var12)) {
                        var10000 = 1911315431 ^ var12;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -207903702 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (857563801 ^ var12)) {
                           var10000 = 674844276 ^ var12;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1664121199) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1462124824 ^ var12)) {
               int var18 = 910749712 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -498659741 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1037896586 ^ var12)) {
                  var18 = 430762785 ^ var12;
                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 185742978) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 670665671);

         throw new IOException("double");
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var49;
      label324: {
         label361: {
            label321: {
               label320: {
                  label319: {
                     label318: {
                        var49 = 1664845983;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 433865979) {
                           var49 = 432026487;
                           if (mc.thePlayer == null) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                    case 31750774:
                                    case 495051394:
                                       return;
                                    case 1591584368:
                                       break;
                                    case 2093338007:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 60034043) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1324773756);

                                       throw new IOException("double");
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -838755400) {
                              break label318;
                           }

                           var49 = 1602263976;
                           if (mc.theWorld == null) {
                              m347(var49, 712633815);
                              return;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -66790078) {
                              var49 = 1707258604;
                              if (this.isEnabled()) {
                                 var49 = m347(var49, 222436735);
                                 if (var1.isPost() != (1753264019 ^ var49)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1141210267) {
                                       int var78 = 971417330 ^ var49;
                                       return;
                                    }
                                    break label324;
                                 }

                                 label310:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                       case 175717548:
                                          var49 ^= 1927453864;
                                       case 518940325:
                                          break label310;
                                       case 1681375321:
                                       default:
                                          break label319;
                                       case 1700136319:
                                    }
                                 }

                                 C359 var11 = C359.INSTANCE;
                                 if (var11.isEnabled(C5.class) != (442643259 ^ var49)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -753821224) {
                                       int var76 = 97986173 ^ var49;
                                       return;
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -753821224) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (1655832376 ^ var49));

                                    int var75 = 1665357602 ^ var49;
                                    throw new RuntimeException("double");
                                 }

                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                       case 52320544:
                                          var49 ^= 558184504;
                                       case 1320937633:
                                          String var35 = this.auraMode.getMode();
                                          this.setSuffix(var35);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -650618855) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -650618855) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (419428693 ^ var49));

                                             int var74 = 1313706435 ^ var49;
                                             throw new RuntimeException("double");
                                          }

                                          var49 = 1463239399 ^ var49;
                                          attacking = (boolean)((byte)(1813006820 ^ var49));
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1619152675) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1619152675) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (1974322553 ^ var49));

                                             int var73 = 178300251 ^ var49;
                                             throw new RuntimeException("double");
                                          }

                                          var49 = 1976220067 ^ var49;
                                          this.m300();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -824737224) {
                                             break label320;
                                          }

                                          var49 = 1708417782 ^ var49;
                                          if (target != null) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -529230453) {
                                                break label361;
                                             }

                                             var49 = 2146459334 ^ var49;
                                             if (mc.currentScreen instanceof GuiContainer == (67030135 ^ var49)) {
                                                label264:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                                      case 62839889:
                                                         var49 ^= 1090989306;
                                                         break label264;
                                                      case 1012622659:
                                                         break;
                                                      case 1220056765:
                                                         break label264;
                                                      case 1802231544:
                                                      default:
                                                         break label324;
                                                   }
                                                }

                                                this.m301(var1);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 399443050) {
                                                   int var58 = 38888492 ^ var49;
                                                   return;
                                                }
                                                break label321;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 536241080) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 536241080) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (834990715 ^ var49));

                                                int var57 = 949112794 ^ var49;
                                                throw new IllegalAccessException("double");
                                             }

                                             var49 ^= 1245912649;
                                          } else {
                                             var49 = 900939919 ^ var49;
                                          }

                                          float var38 = var1.getYaw();
                                          this.f467 = var38;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1307480562) {
                                             break label321;
                                          }

                                          var49 = 503730467 ^ var49;
                                          float var40 = var1.getPitch();
                                          this.f468 = var40;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1109649174) {
                                             var49 = 1504792939 ^ var49;
                                             if (mc.currentScreen instanceof GuiContainer != (235590262 ^ var49)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1884722096) {
                                                   break label361;
                                                }

                                                var49 = 1665235141 ^ var49;
                                                this.f470.clearBlockAndRelease();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1784501659) {
                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 88352010) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (2117870700 ^ var49)) {
                                                         int var59 = 1850559590 ^ var49;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1345604613
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (363032447 ^ var49)) {
                                                            var59 = 1449023345 ^ var49;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1784501659
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1345916211 ^ var49)) {
                                                               var59 = 1721876005 ^ var49;
                                                               throw new IllegalAccessException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                var49 = m347(var49, 2027904448);

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49) != 164662010) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var47) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var49)) {
                                                      case -1398293608:
                                                         var49 = 1420263068 ^ var49;
                                                         break;
                                                      case 60034043:
                                                         var49 = 557910160 ^ var49;
                                                         break;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 161238906) {
                                                   break label320;
                                                }

                                                var49 = m347(var49, 935204621);
                                             } else {
                                                var49 = 1821851071 ^ var49;
                                                C135 var27 = this.f470;
                                                String var43 = this.autoBlockMode.getMode();
                                                var27.disengage(var43);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 351239755) {
                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -39278032) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1721445773 ^ var49)) {
                                                         int var67 = 362551351 ^ var49;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 351239755
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1158478196 ^ var49)) {
                                                            var67 = 2103364983 ^ var49;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                var49 = 336621867 ^ var49;
                                             }

                                             blocking = this.f470.isBlockingVisual();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1267927277) {
                                                int var66 = 49630138 ^ var49;
                                                return;
                                             }
                                             break label319;
                                          }
                                          break label318;
                                       case 187711454:
                                          break;
                                       case 1844300776:
                                       default:
                                          break label320;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 773166947) {
                                 return;
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 773166947) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (127638399 ^ var49)) {
                              int var10000 = 66212499 ^ var49;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 433865979 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (576362908 ^ var49)) {
                                 var10000 = 1168858653 ^ var49;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -66790078 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (484804224 ^ var49)) {
                                    var10000 = 929508788 ^ var49;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -838755400) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (158390252 ^ var49)) {
                           int var79 = 99005304 ^ var49;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1109649174 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1949697448 ^ var49)) {
                              var79 = 1714522844 ^ var49;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1267927277) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (22735200 ^ var49)) {
                        int var64 = 1343456309 ^ var49;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1547261245 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (627983056 ^ var49)) {
                           var64 = 268478970 ^ var49;
                           throw new IOException();
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 161238906) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (662655523 ^ var49)) {
                     int var71 = 1475937229 ^ var49;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -824737224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1278326168 ^ var49)) {
                        var71 = 1102499310 ^ var49;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 399443050) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1267053916 ^ var49)) {
                  int var69 = 709904002 ^ var49;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1307480562 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1861459116 ^ var49)) {
                     var69 = 423051980 ^ var49;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -529230453) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (160811908 ^ var49)) {
               int var62 = 603389638 ^ var49;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1884722096 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1793117091 ^ var49)) {
                  var62 = 1545060548 ^ var49;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1141210267) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (1175322478 ^ var49));

      int var77 = 2075956513 ^ var49;
      throw new IllegalAccessException("double");
   }

   private void m300() {
      int var103;
      label404: {
         label403: {
            label402: {
               label401: {
                  label400: {
                     label399: {
                        label420: {
                           var103 = 2098162909;
                           label396:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -394565909) {
                              var103 = 1956851903;
                              C295 var56 = this.animals;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1525053957) {
                                 break label420;
                              }

                              var103 = 180994208;
                              boolean var57 = var56.isEnabled();
                              boolean var91 = this.monsters.isEnabled();
                              C295 var96 = this.invisible;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1447953664) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1447953664) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1329724136);

                                 throw new IllegalAccessException("double");
                              }

                              var103 = 1059520151;
                              boolean var97 = var96.isEnabled();
                              boolean var99 = this.throughWalls.isEnabled();
                              float var100 = this.m312();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -113773383) {
                                 break label399;
                              }

                              var103 = 1270138210;
                              List var58 = C201.getTargets(var57, var91, var97, var99, var100);
                              this.f463 = var58;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1571171090) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1571171090) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 583943167);

                                 throw new IllegalAccessException("double");
                              }

                              var103 = 1510677900;
                              C52 var11 = this.auraMode;
                              String var59 = orwygkobzl(m332(), var103);
                              if (var11.is(var59)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -799478686) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -799478686) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1101018668);

                                    throw new IOException("double");
                                 }

                                 var103 = 1714582404;
                                 int var15 = this.f463.size();
                                 byte var60 = 1;
                                 if (var15 > var60) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 831757347) {
                                       break label403;
                                    }

                                    var103 = 79785269;
                                    ArrayList var16 = new ArrayList();
                                    ArrayList var7 = var16;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 638282152) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -877990214) {
                                          }
                                       } while (
                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 420784492
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 39401825
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1278535503
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 638282152
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 933692729
                                       );

                                       throw new IOException("double");
                                    }

                                    var103 = 361579771;
                                    Iterator var8 = this.f463.iterator();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1402329128) {
                                       break label403;
                                    }

                                    var103 = 1144213875;

                                    while (var8.hasNext() != (1144213875 ^ var103)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 563776410) {
                                          break label403;
                                       }

                                       var103 = 1594123004 ^ var103;
                                       EntityLivingBase var9 = (EntityLivingBase)var8.next();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -642147208) {
                                          break label404;
                                       }

                                       var103 = 1919795720 ^ var103;
                                       float var88 = (float)this.attackRange.getValue().doubleValue();
                                       if (C201.isEntityWithinRange(var9, var88) != (1767567751 ^ var103)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1255640123) {
                                             break label403;
                                          }

                                          var103 = 203219003 ^ var103;
                                          var7.add(var9);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 707825123) {
                                             break label400;
                                          }

                                          var103 ^= 4357441;
                                       } else {
                                          var103 = m347(var103, 207527290);
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 673409003) {
                                          break label400;
                                       }

                                       var103 = m347(var103, 1842256812);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var103) != 17381350) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var105) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var103)) {
                                             case 39401825:
                                                var103 = m347(var103, 307487871);
                                                break;
                                             case 1180154504:
                                                var103 = m347(var103, 986854402);
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1866065255) {
                                             break label402;
                                          }

                                          var103 = 1982566944 ^ var103;
                                       }
                                    }

                                    var103 = 2139883792 ^ var103;
                                    this.f463 = var7;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -570768615) {
                                       break label400;
                                    }

                                    var103 = 1756849864 ^ var103;
                                 } else {
                                    var103 = m347(var103, 893013295);
                                 }
                              } else {
                                 var103 = m347(var103, 151200551);
                              }

                              if (this.f463.isEmpty() != (1393049259 ^ var103)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1740507814) {
                                    break label402;
                                 }

                                 var103 = 1323741446 ^ var103;
                                 target = null;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -277578392) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -277578392) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != (1356289459 ^ var103));

                                    int var135 = 134043447 ^ var103;
                                    throw new IOException("double");
                                 }

                                 var103 = 1408754554 ^ var103;
                                 byte var82 = (byte)(1310289111 ^ var103);
                                 this.f465 = var82;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 1892378298) {
                                    int var134 = 392966400 ^ var103;
                                    return;
                                 }
                                 break label399;
                              }

                              var103 = m347(var103, 366044991);
                              C52 var27 = this.auraMode;
                              String var62 = orwygkobzl(m331(), var103);
                              if (var27.is(var62) != (1188649364 ^ var103)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 919260322) {
                                    var103 = 1081093710 ^ var103;
                                    List var30 = this.f463;
                                    byte var63 = (byte)(111769562 ^ var103);
                                    target = (EntityLivingBase)var30.get(var63);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 894156496) {
                                       break label402;
                                    }

                                    var103 = 1474194448 ^ var103;
                                    byte var64 = (byte)(1366760394 ^ var103);
                                    this.f465 = var64;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1950818734) {
                                       label318:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var103)) {
                                             case 232166560:
                                                var103 ^= 1807697393;
                                             case 399231583:
                                                break label318;
                                             case 1245956400:
                                                break;
                                             case 1845365001:
                                             default:
                                                break label404;
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var103) != 31722586) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var104) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var103)) {
                                             case -700255783:
                                                var103 = 1768231850 ^ var103;
                                                break;
                                             case 998117162:
                                                var103 = 348294260 ^ var103;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1653969782) {
                                          m347(var103, 1671505234);
                                          return;
                                       }
                                       break label402;
                                    }
                                    break label401;
                                 }
                                 break label400;
                              }

                              var103 = m347(var103, 816435216);
                              int var35 = this.f465;
                              int var67 = this.f463.size();
                              if (var35 >= var67) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1283175389) {
                                    break label403;
                                 }

                                 var103 = 202930313 ^ var103;
                                 byte var68 = (byte)(2053697805 ^ var103);
                                 this.f465 = var68;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -750286741) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -750286741) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != (1564070214 ^ var103));

                                    int var10000 = 473231927 ^ var103;
                                    throw new RuntimeException("double");
                                 }

                                 var103 = 1320497097 ^ var103;
                              } else {
                                 var103 = 1118656320 ^ var103;
                              }

                              C311 var38 = this.f464;
                              long var74 = (long)this.switchDelay.getValue().doubleValue();
                              if (var38.hasTimeElapsed(var74) != (886955716 ^ var103)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1494288863) {
                                    break label396;
                                 }

                                 var103 = 412947893 ^ var103;
                                 int var77 = this.f465;
                                 byte var92 = (byte)(742443888 ^ var103);
                                 int var78 = var77 + var92;
                                 int var95 = this.f463.size();
                                 int var79 = var78 % var95;
                                 this.f465 = var79;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1644583817) {
                                    break label402;
                                 }

                                 var103 = 85165403 ^ var103;
                                 this.f464.reset();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1251635537) {
                                    break label420;
                                 }

                                 var103 = 577085948 ^ var103;
                              } else {
                                 label380:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var103)) {
                                       case 107866950:
                                          var103 ^= 1072378130;
                                          break label380;
                                       case 553025299:
                                       default:
                                          break label400;
                                       case 841540459:
                                          break;
                                       case 1517203873:
                                          break label380;
                                    }
                                 }
                              }

                              List var44 = this.f463;
                              int var81 = this.f465;
                              target = (EntityLivingBase)var44.get(var81);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 1505197744) {
                                 int var125 = 993691413 ^ var103;
                                 return;
                              }
                              break label401;
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -394565909) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1536213465 ^ var103)) {
                                 int var123 = 383370618 ^ var103;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1494288863
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1557197669 ^ var103)) {
                                    var123 = 1768675233 ^ var103;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1525053957) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1569729954 ^ var103)) {
                              int var144 = 1318744122 ^ var103;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 1251635537 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1195388615 ^ var103)
                                 )
                               {
                                 var144 = 1797728795 ^ var103;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -113773383) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1922645471 ^ var103)) {
                           int var142 = 1142800996 ^ var103;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 1892378298 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (142862786 ^ var103)) {
                              var142 = 759183734 ^ var103;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 707825123) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (340684828 ^ var103)) {
                        int var126 = 2087972115 ^ var103;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 919260322 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (177465238 ^ var103)) {
                           var126 = 1291017099 ^ var103;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 673409003 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1080301990 ^ var103)) {
                              var126 = 496128711 ^ var103;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -570768615 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (366584923 ^ var103)) {
                                 var126 = 46153380 ^ var103;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1505197744) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1780410044 ^ var103)) {
                     int var130 = 848220431 ^ var103;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1950818734 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (169871323 ^ var103)) {
                        var130 = 410144124 ^ var103;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1740507814) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (169524780 ^ var103)) {
                  int var136 = 393076475 ^ var103;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1866065255 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (484142990 ^ var103)) {
                     var136 = 1225687217 ^ var103;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -700255783 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1310275998 ^ var103)) {
                        var136 = 250831324 ^ var103;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 1644583817 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1086352194 ^ var103)) {
                           var136 = 308412533 ^ var103;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1653969782 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1496573670 ^ var103)) {
                              var136 = 402213712 ^ var103;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 894156496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (437805236 ^ var103)) {
                                 var136 = 358856726 ^ var103;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 998117162) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (479081720 ^ var103)) {
               int var117 = 1115339117 ^ var103;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 1255640123 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1063097500 ^ var103)) {
                  var117 = 749174886 ^ var103;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 563776410 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (2107436965 ^ var103)) {
                     var117 = 1997779753 ^ var103;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 831757347 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (618850421 ^ var103)) {
                        var117 = 39809805 ^ var103;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1402329128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (2096510628 ^ var103)) {
                           var117 = 1817041134 ^ var103;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1283175389 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (539944079 ^ var103)) {
                              var117 = 1909239229 ^ var103;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1180154504) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1772026509 ^ var103)) {
            int var132 = 1084211516 ^ var103;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -642147208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1249263527 ^ var103)) {
               var132 = 196205752 ^ var103;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private void m301(C108 var1) {
      int var167 = 1309297813;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1884447914) {
         label1326: {
            label1325: {
               label1324: {
                  label1449: {
                     label1321: {
                        label1320: {
                           label1319: {
                              label1318: {
                                 label1441: {
                                    label1450: {
                                       label1443: {
                                          label1313: {
                                             label1312: {
                                                label1444: {
                                                   label1310: {
                                                      label1309: {
                                                         label1308: {
                                                            label1307: {
                                                               label1306: {
                                                                  label1305: {
                                                                     label1304: {
                                                                        label1303: {
                                                                           label1302: {
                                                                              label1335: {
                                                                                 var167 = 1699785054;
                                                                                 long var20 = this.f466;
                                                                                 if (var20 > 0L) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 713378547) {
                                                                                       break label1335;
                                                                                    }

                                                                                    var167 = 988248783;
                                                                                    long var119 = this.f466;
                                                                                    long var121 = var119 - 50L;
                                                                                    this.f466 = var121;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -683944327) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -683944327) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 467045043
                                                                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1238588849
                                                                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 797482158
                                                                                       );

                                                                                       throw new RuntimeException("double");
                                                                                    }

                                                                                    var167 = 1057447332;
                                                                                 } else {
                                                                                    var167 = m347(var167, 1515713786);
                                                                                 }

                                                                                 label1299: {
                                                                                    label1445: {
                                                                                       label1297: {
                                                                                          float var9 = (float)C274.distanceToEntity(target);
                                                                                          label1296:
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -130355935) {
                                                                                             label1338: {
                                                                                                var167 = 2078560342 ^ var167;
                                                                                                if (this.m311() != (1155730930 ^ var167)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 655912850) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               != 655912850
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != (963972416 ^ var167)
                                                                                                      );

                                                                                                      int var209 = 511961875 ^ var167;
                                                                                                      throw new IOException("double");
                                                                                                   }

                                                                                                   var167 = 729912592 ^ var167;
                                                                                                   double var31 = var9;
                                                                                                   double var153 = this.m313();
                                                                                                   double var303;
                                                                                                   if ((
                                                                                                         (var303 = var31 - var153) == 0.0
                                                                                                            ? 0
                                                                                                            : (var303 < 0.0 ? -1 : 1)
                                                                                                      )
                                                                                                      <= (1868732642 ^ var167)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != 2064959251) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                  != 2064959251
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               != (465274809 ^ var167)
                                                                                                         );

                                                                                                         int var10000 = 1328592981 ^ var167;
                                                                                                         throw new IOException("double");
                                                                                                      }

                                                                                                      var167 = 974374477 ^ var167;
                                                                                                      this.m314(var1);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != -1416956550) {
                                                                                                         break label1325;
                                                                                                      }

                                                                                                      label1286:
                                                                                                      while (true) {
                                                                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                            case 93057538:
                                                                                                               var167 ^= 963219982;
                                                                                                               break label1286;
                                                                                                            case 607902659:
                                                                                                               break;
                                                                                                            case 1274739019:
                                                                                                            default:
                                                                                                               break label1326;
                                                                                                            case 1302764963:
                                                                                                               break label1286;
                                                                                                         }
                                                                                                      }

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)
                                                                                                            != 24141935) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new IOException();
                                                                                                      } catch (IOException var176) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                                                            case 578925112:
                                                                                                               var167 = 1041134190 ^ var167;
                                                                                                               break;
                                                                                                            case 1623614731:
                                                                                                               var167 = m347(var167, 1447463048);
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new IllegalAccessException("Error in hash");
                                                                                                         }
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != -755883703) {
                                                                                                         break label1302;
                                                                                                      }

                                                                                                      var167 = 398398683 ^ var167;
                                                                                                      break label1338;
                                                                                                   }

                                                                                                   var167 = 894113175 ^ var167;
                                                                                                } else {
                                                                                                   var167 = m347(var167, 516587655);
                                                                                                }

                                                                                                float var149 = var1.getYaw();
                                                                                                this.f467 = var149;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -783520854) {
                                                                                                   break label1297;
                                                                                                }

                                                                                                var167 ^= 897274398;
                                                                                                float var151 = var1.getPitch();
                                                                                                this.f468 = var151;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 2056715099) {
                                                                                                   break label1445;
                                                                                                }

                                                                                                var167 ^= 1119063961;
                                                                                             }

                                                                                             float var118;
                                                                                             if (this.m311() != (769741042 ^ var167)) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1862961041) {
                                                                                                   break label1307;
                                                                                                }

                                                                                                var167 = 31823880 ^ var167;
                                                                                                var118 = this.f467;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1613121489) {
                                                                                                   break label1324;
                                                                                                }

                                                                                                var167 = m347(var167, 1107650735);

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167) != 86198437) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new IllegalAccessException();
                                                                                                } catch (IllegalAccessException var175) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                                                      case -308637071:
                                                                                                         var167 = 1489172979 ^ var167;
                                                                                                         break;
                                                                                                      case 1879900843:
                                                                                                         var167 = m347(var167, 191892456);
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IllegalAccessException("Error in hash");
                                                                                                   }
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 730684907) {
                                                                                                   break label1307;
                                                                                                }

                                                                                                var167 = 2065481181 ^ var167;
                                                                                             } else {
                                                                                                label1276:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                      case 149201205:
                                                                                                         var167 ^= 1835251897;
                                                                                                         break label1276;
                                                                                                      case 301961157:
                                                                                                         break;
                                                                                                      case 529632819:
                                                                                                      default:
                                                                                                         break label1299;
                                                                                                      case 1762926514:
                                                                                                         break label1276;
                                                                                                   }
                                                                                                }

                                                                                                var118 = mc.thePlayer.rotationYaw;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 68633178) {
                                                                                                   break label1335;
                                                                                                }

                                                                                                var167 = 1592786475 ^ var167;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -211242240) {
                                                                                                break label1302;
                                                                                             }

                                                                                             var167 = 1400566909 ^ var167;
                                                                                             float var110;
                                                                                             if (this.m311() != (1293410845 ^ var167)) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1757352170) {
                                                                                                   break label1307;
                                                                                                }

                                                                                                var167 ^= 370599064;
                                                                                                var110 = this.f468;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -670550998) {
                                                                                                   break label1304;
                                                                                                }

                                                                                                label1264:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                      case 5351328:
                                                                                                         var167 ^= 458623715;
                                                                                                         break label1264;
                                                                                                      case 898838752:
                                                                                                      default:
                                                                                                         break label1335;
                                                                                                      case 1001065645:
                                                                                                         break;
                                                                                                      case 1948856165:
                                                                                                         break label1264;
                                                                                                   }
                                                                                                }

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167) != 212396114) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new IOException();
                                                                                                } catch (IOException var174) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                                                      case 45638450:
                                                                                                         var167 = m347(var167, 1756765684);
                                                                                                         break;
                                                                                                      case 1477367114:
                                                                                                         var167 = m347(var167, 1675676475);
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IOException("Error in hash");
                                                                                                   }
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1191742609) {
                                                                                                   break label1303;
                                                                                                }

                                                                                                var167 = 2142244860 ^ var167;
                                                                                             } else {
                                                                                                var167 = m347(var167, 1508596575);
                                                                                                var110 = mc.thePlayer.rotationPitch;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1478112752) {
                                                                                                   break label1303;
                                                                                                }

                                                                                                var167 = 1135453996 ^ var167;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1165429902) {
                                                                                                break label1304;
                                                                                             }

                                                                                             var167 ^= 24675382;
                                                                                             if (this.m303() != (1445567064 ^ var167)) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1320365374) {
                                                                                                   break label1321;
                                                                                                }

                                                                                                var167 = 179050323 ^ var167;
                                                                                                float var145 = var1.getYaw();
                                                                                                this.f467 = var145;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -466851750) {
                                                                                                   break label1443;
                                                                                                }

                                                                                                var167 = 1667223153 ^ var167;
                                                                                                float var147 = var1.getPitch();
                                                                                                this.f468 = var147;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -19784751) {
                                                                                                   break label1444;
                                                                                                }

                                                                                                var167 = 1035955407 ^ var167;
                                                                                                this.f470.clearBlock();
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 321486248) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 321486248
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != (1289335723 ^ var167)
                                                                                                   );

                                                                                                   int var281 = 1823139669 ^ var167;
                                                                                                   throw new IllegalAccessException("double");
                                                                                                }

                                                                                                var167 = 431245990 ^ var167;
                                                                                                blocking = (boolean)((byte)(466707731 ^ var167));
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -561305448) {
                                                                                                   int var280 = 854265509 ^ var167;
                                                                                                   return;
                                                                                                }
                                                                                                break label1308;
                                                                                             }

                                                                                             label1087:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                   case 116444451:
                                                                                                      var167 ^= 1839617123;
                                                                                                      break label1087;
                                                                                                   case 159962353:
                                                                                                   default:
                                                                                                      break label1306;
                                                                                                   case 223232413:
                                                                                                      break;
                                                                                                   case 1769862918:
                                                                                                      break label1087;
                                                                                                }
                                                                                             }

                                                                                             byte var12 = this.m302();
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -595693095) {
                                                                                                break label1307;
                                                                                             }

                                                                                             var167 = 571716886 ^ var167;
                                                                                             double var46 = var9;
                                                                                             double var156 = this.m313();
                                                                                             byte var49;
                                                                                             double var304;
                                                                                             if ((
                                                                                                   (var304 = var46 - var156) == 0.0
                                                                                                      ? 0
                                                                                                      : (var304 < 0.0 ? -1 : 1)
                                                                                                )
                                                                                                <= (429685549 ^ var167)) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -857482904) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != -857482904
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != (1479839013 ^ var167)
                                                                                                   );

                                                                                                   int var212 = 230341468 ^ var167;
                                                                                                   throw new IllegalAccessException("double");
                                                                                                }

                                                                                                var167 = 56976102 ^ var167;
                                                                                                var49 = (byte)(452532682 ^ var167);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -674705832) {
                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != -674705832
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         == (288038939 ^ var167)) {
                                                                                                         int var210 = 1730200520 ^ var167;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               == 373915147
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               == (2030705957 ^ var167)) {
                                                                                                            var210 = 1051197223 ^ var167;
                                                                                                            throw new RuntimeException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var167 = 927960508 ^ var167;

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167) != 143757840) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new IOException();
                                                                                                } catch (IOException var173) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                                                      case 1305830288:
                                                                                                         var167 = 376768235 ^ var167;
                                                                                                         break;
                                                                                                      case 1840554937:
                                                                                                         var167 = 846806766 ^ var167;
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new RuntimeException("Error in hash");
                                                                                                   }
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -25340728) {
                                                                                                   break label1325;
                                                                                                }

                                                                                                var167 = 318239483 ^ var167;
                                                                                             } else {
                                                                                                var167 = m347(var167, 1817392775);
                                                                                                var49 = (byte)(1976520106 ^ var167);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1367708333) {
                                                                                                   break label1308;
                                                                                                }

                                                                                                var167 = 2029458888 ^ var167;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1774371600) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1774371600
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                      != (1803699362 ^ var167)
                                                                                                );

                                                                                                int var268 = 368119408 ^ var167;
                                                                                                throw new RuntimeException("double");
                                                                                             }

                                                                                             byte var116;
                                                                                             label1346: {
                                                                                                var167 = 490030998 ^ var167;
                                                                                                if (var12 != (269295604 ^ var167)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -2140602464
                                                                                                      )
                                                                                                    {
                                                                                                      break label1318;
                                                                                                   }

                                                                                                   var167 = 254812995 ^ var167;
                                                                                                   C52 var52 = this.autoBlockMode;
                                                                                                   String var124 = orwygkobzl(m334(), var167);
                                                                                                   if (var52.is(var124) == (524106935 ^ var167)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != -102111816) {
                                                                                                         break label1324;
                                                                                                      }

                                                                                                      var167 = 915406385 ^ var167;
                                                                                                      if (this.f470.canAutoBlock() != (699581062 ^ var167)) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != 1301681201) {
                                                                                                            break label1449;
                                                                                                         }

                                                                                                         var167 ^= 1978282848;
                                                                                                         var116 = (byte)(1549332967 ^ var167);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != -490238158) {
                                                                                                            break label1299;
                                                                                                         }

                                                                                                         var167 = m347(var167, 1115415892);

                                                                                                         try {
                                                                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)
                                                                                                               != 174319163) {
                                                                                                               throw null;
                                                                                                            }

                                                                                                            throw new RuntimeException();
                                                                                                         } catch (RuntimeException var172) {
                                                                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                                                               case -1465056775:
                                                                                                                  var167 = m347(var167, 2029889064);
                                                                                                                  break;
                                                                                                               case -250042992:
                                                                                                                  var167 = m347(var167, 1405817509);
                                                                                                                  break;
                                                                                                               default:
                                                                                                                  throw new RuntimeException("Error in hash");
                                                                                                            }
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != 1866477754) {
                                                                                                            break label1320;
                                                                                                         }

                                                                                                         var167 = 1718487953 ^ var167;
                                                                                                         break label1346;
                                                                                                      }

                                                                                                      label1244:
                                                                                                      while (true) {
                                                                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                            case 13267281:
                                                                                                               var167 ^= 427787214;
                                                                                                               break label1244;
                                                                                                            case 484910901:
                                                                                                               break;
                                                                                                            case 734449664:
                                                                                                            default:
                                                                                                               break label1310;
                                                                                                            case 1053908196:
                                                                                                               break label1244;
                                                                                                         }
                                                                                                      }
                                                                                                   } else {
                                                                                                      var167 = 804290047 ^ var167;
                                                                                                   }
                                                                                                } else {
                                                                                                   label1253:
                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                         case 253328869:
                                                                                                            var167 ^= 549478076;
                                                                                                            break label1253;
                                                                                                         case 722436136:
                                                                                                         default:
                                                                                                            break label1309;
                                                                                                         case 2092169241:
                                                                                                            break;
                                                                                                         case 2118579177:
                                                                                                            break label1253;
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var116 = (byte)(818757960 ^ var167);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -2039870911) {
                                                                                                   break label1306;
                                                                                                }

                                                                                                var167 = 457919694 ^ var167;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1546677297) {
                                                                                                break label1308;
                                                                                             }

                                                                                             byte var117;
                                                                                             label1349: {
                                                                                                var167 = 533148157 ^ var167;
                                                                                                C52 var58 = this.autoBlockMode;
                                                                                                String var125 = orwygkobzl(m336(), var167);
                                                                                                if (var58.is(var125) == (876690555 ^ var167)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1576410151
                                                                                                      )
                                                                                                    {
                                                                                                      break label1310;
                                                                                                   }

                                                                                                   var167 ^= 1486098966;
                                                                                                   C52 var61 = this.autoBlockMode;
                                                                                                   String var126 = orwygkobzl(m333(), var167);
                                                                                                   if (var61.is(var126) == (1825910381 ^ var167)) {
                                                                                                      var167 = m347(var167, 591098627);
                                                                                                      var117 = (byte)(1341021550 ^ var167);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != 2138237810) {
                                                                                                         break label1444;
                                                                                                      }

                                                                                                      var167 = 756754589 ^ var167;
                                                                                                      break label1349;
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1722381163) {
                                                                                                      break label1318;
                                                                                                   }

                                                                                                   var167 ^= 205734400;
                                                                                                } else {
                                                                                                   var167 = m347(var167, 1423396886);
                                                                                                }

                                                                                                var117 = (byte)(1620470892 ^ var167);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 78865259) {
                                                                                                   break label1445;
                                                                                                }

                                                                                                label1224:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                      case 186847877:
                                                                                                         var167 ^= 378385837;
                                                                                                         break label1224;
                                                                                                      case 657237331:
                                                                                                      default:
                                                                                                         break label1304;
                                                                                                      case 684437457:
                                                                                                         break label1224;
                                                                                                      case 773241780:
                                                                                                   }
                                                                                                }

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167) != 81101823) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new RuntimeException();
                                                                                                } catch (RuntimeException var171) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                                                      case -1327575549:
                                                                                                         var167 = 2069922009 ^ var167;
                                                                                                         break;
                                                                                                      case 195966954:
                                                                                                         var167 = 1276026852 ^ var167;
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IOException("Error in hash");
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1809500360) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               != 1809500360
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != (1415554451 ^ var167)
                                                                                                      );

                                                                                                      int var264 = 1004092617 ^ var167;
                                                                                                      throw new IllegalAccessException("double");
                                                                                                   }
                                                                                                }

                                                                                                label1217:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                      case 169800155:
                                                                                                         var167 ^= 1871588586;
                                                                                                         break label1217;
                                                                                                      case 310275502:
                                                                                                      default:
                                                                                                         break label1312;
                                                                                                      case 1194846725:
                                                                                                         break label1217;
                                                                                                      case 2015558127:
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 397127579) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 397127579
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                      != (337124104 ^ var167)
                                                                                                );

                                                                                                int var263 = 2032537305 ^ var167;
                                                                                                throw new IOException("double");
                                                                                             }

                                                                                             byte var115;
                                                                                             label1351: {
                                                                                                label1352: {
                                                                                                   var167 = 1167070834 ^ var167;
                                                                                                   if (var116 != (660956033 ^ var167)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != 992680969) {
                                                                                                         break label1449;
                                                                                                      }

                                                                                                      var167 ^= 1460924049;
                                                                                                      if (var117 == (1886817552 ^ var167)) {
                                                                                                         var167 = m347(var167, 2059983982);
                                                                                                         break label1352;
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != -2085328765) {
                                                                                                         break label1307;
                                                                                                      }

                                                                                                      var167 ^= 1743175982;
                                                                                                      if (var49 != (395332670 ^ var167)) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != -1132305936) {
                                                                                                            break label1318;
                                                                                                         }

                                                                                                         var167 = 489561408 ^ var167;
                                                                                                         break label1352;
                                                                                                      }

                                                                                                      var167 = m347(var167, 2116331503);
                                                                                                   } else {
                                                                                                      var167 = m347(var167, 1322354768);
                                                                                                   }

                                                                                                   var115 = (byte)(1773464529 ^ var167);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1302814347) {
                                                                                                      break label1312;
                                                                                                   }

                                                                                                   var167 = 918379334 ^ var167;
                                                                                                   break label1351;
                                                                                                }

                                                                                                var115 = (byte)(180244863 ^ var167);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1441958896) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != 1441958896
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != (268402703 ^ var167)
                                                                                                   );

                                                                                                   int var217 = 1990123568 ^ var167;
                                                                                                   throw new IOException("double");
                                                                                                }

                                                                                                var167 = m347(var167, 1482256311);

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167) != 10509122) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new IOException();
                                                                                                } catch (IOException var170) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                                                      case -1757809078:
                                                                                                         var167 = m347(var167, 998941966);
                                                                                                         break;
                                                                                                      case -142038782:
                                                                                                         var167 = 933007079 ^ var167;
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new RuntimeException("Error in hash");
                                                                                                   }
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1265425979) {
                                                                                                   break label1326;
                                                                                                }

                                                                                                var167 = m347(var167, 912534352);
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -129137478) {
                                                                                                break label1313;
                                                                                             }

                                                                                             var167 = 1563283102 ^ var167;
                                                                                             if (var115 == (35945993 ^ var167)) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 287567944) {
                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != -142038782
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         == (503891498 ^ var167)) {
                                                                                                         int var223 = 1414483773 ^ var167;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               == 287567944
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               == (148200684 ^ var167)) {
                                                                                                            var223 = 1039789947 ^ var167;
                                                                                                            throw new IllegalAccessException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var167 = 755472317 ^ var167;
                                                                                                C135 var68 = this.f470;
                                                                                                String var129 = this.autoBlockMode.getMode();
                                                                                                var68.disengage(var129);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 2032094625) {
                                                                                                   break label1296;
                                                                                                }

                                                                                                var167 = 1671094073 ^ var167;
                                                                                             } else {
                                                                                                var167 = 1318930564 ^ var167;
                                                                                             }

                                                                                             if (var12 == (1287206541 ^ var167)) {
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                      case 78025992:
                                                                                                         var167 ^= 163288096;
                                                                                                         break label1305;
                                                                                                      case 292449363:
                                                                                                         break;
                                                                                                      case 423509649:
                                                                                                      default:
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                  != 1840554937
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               != (1153576592 ^ var167)
                                                                                                         );

                                                                                                         int var257 = 1825490192 ^ var167;
                                                                                                         throw new RuntimeException("double");
                                                                                                      case 612936251:
                                                                                                         break label1305;
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1707717738) {
                                                                                                break label1450;
                                                                                             }

                                                                                             var167 ^= 2110894005;
                                                                                             C135.PreResult var17;
                                                                                             if (var115 != (828938552 ^ var167)) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1958426175) {
                                                                                                   break label1312;
                                                                                                }

                                                                                                var167 = 508456592 ^ var167;
                                                                                                C52 var72 = this.autoBlockMode;
                                                                                                String var130 = orwygkobzl(m335(), var167);
                                                                                                if (var72.is(var130) != (791082920 ^ var167)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 2033696065) {
                                                                                                      break label1321;
                                                                                                   }

                                                                                                   var167 ^= 1269446978;
                                                                                                   this.f466 = 0L;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 610694995) {
                                                                                                      break label1309;
                                                                                                   }

                                                                                                   var167 = 2059950805 ^ var167;
                                                                                                } else {
                                                                                                   var167 = m347(var167, 828531607);
                                                                                                }

                                                                                                C135 var76 = this.f470;
                                                                                                String var135 = this.autoBlockMode.getMode();
                                                                                                long var162 = this.f466;
                                                                                                var17 = var76.runPre(var135, (boolean)var49, var162);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -232480264) {
                                                                                                   break label1320;
                                                                                                }

                                                                                                var167 = 1971858542 ^ var167;
                                                                                                if (var17.skipAttack != (1808578641 ^ var167)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1583727243) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               != 1583727243
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != (2067281955 ^ var167)
                                                                                                      );

                                                                                                      int var228 = 1304196874 ^ var167;
                                                                                                      throw new IOException("double");
                                                                                                   }

                                                                                                   var167 = 301041010 ^ var167;
                                                                                                   var12 = (byte)(2050833699 ^ var167);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -773199589) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               != -773199589
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != (1629084795 ^ var167)
                                                                                                      );

                                                                                                      int var227 = 309494743 ^ var167;
                                                                                                      throw new IllegalAccessException("double");
                                                                                                   }

                                                                                                   var167 = 418648802 ^ var167;

                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)
                                                                                                         != 258321996) {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new IllegalAccessException();
                                                                                                   } catch (IllegalAccessException var169) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                                                         case 373915147:
                                                                                                            var167 = 1631090115 ^ var167;
                                                                                                            break;
                                                                                                         case 400576754:
                                                                                                            var167 = 1091391516 ^ var167;
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new RuntimeException("Error in hash");
                                                                                                      }
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 529190928) {
                                                                                                      break label1319;
                                                                                                   }

                                                                                                   label1174:
                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                         case 62015376:
                                                                                                            var167 ^= 1252690367;
                                                                                                         case 156728723:
                                                                                                            break label1174;
                                                                                                         case 787780557:
                                                                                                            break;
                                                                                                         case 1334341448:
                                                                                                         default:
                                                                                                            break label1297;
                                                                                                      }
                                                                                                   }
                                                                                                } else {
                                                                                                   var167 = 580348908 ^ var167;
                                                                                                }
                                                                                             } else {
                                                                                                label1167:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                      case 107690460:
                                                                                                         break label1167;
                                                                                                      case 263887284:
                                                                                                         var167 ^= 1749527036;
                                                                                                         break label1167;
                                                                                                      case 1158882462:
                                                                                                      default:
                                                                                                         break label1450;
                                                                                                      case 1436055508:
                                                                                                   }
                                                                                                }

                                                                                                C135.PreResult var102 = new C135.PreResult();
                                                                                                var17 = var102;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -914782686) {
                                                                                                   break label1312;
                                                                                                }

                                                                                                var167 = 276095865 ^ var167;
                                                                                             }

                                                                                             EntityLivingBase var81 = target;
                                                                                             C60 var137 = this.attackRange;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1256103402) {
                                                                                                break label1307;
                                                                                             }

                                                                                             var167 ^= 1811430318;
                                                                                             float var141 = (float)var137.getValue().doubleValue();
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 354369689) {
                                                                                                break label1307;
                                                                                             }

                                                                                             var167 = 1645185697 ^ var167;
                                                                                             byte var18 = C201.isEntityWithinRange(var81, var141);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 90379666) {
                                                                                                break label1441;
                                                                                             }

                                                                                             byte var101;
                                                                                             label1359: {
                                                                                                var167 = 1493616163 ^ var167;
                                                                                                if (var12 != (430613649 ^ var167)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -850058104) {
                                                                                                      break label1319;
                                                                                                   }

                                                                                                   var167 = 2091915558 ^ var167;
                                                                                                   if (this.m304(var118, var110) != (1696251319 ^ var167)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != 685108667) {
                                                                                                         break label1441;
                                                                                                      }

                                                                                                      var167 = 923861791 ^ var167;
                                                                                                      if (this.m306() != (1376501416 ^ var167)) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != -1872890558) {
                                                                                                            break label1319;
                                                                                                         }

                                                                                                         var167 = 617335288 ^ var167;
                                                                                                         var101 = (byte)(1992324945 ^ var167);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != -1241269629) {
                                                                                                            break label1302;
                                                                                                         }

                                                                                                         var167 = 278690893 ^ var167;

                                                                                                         try {
                                                                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)
                                                                                                               != 106050516) {
                                                                                                               throw null;
                                                                                                            }

                                                                                                            throw new IllegalAccessException();
                                                                                                         } catch (IllegalAccessException var168) {
                                                                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                                                               case -546775807:
                                                                                                                  var167 = 1721316228 ^ var167;
                                                                                                                  break;
                                                                                                               case 853563627:
                                                                                                                  var167 = 992486201 ^ var167;
                                                                                                                  break;
                                                                                                               default:
                                                                                                                  throw new IllegalAccessException(
                                                                                                                     "Error in hash"
                                                                                                                  );
                                                                                                            }
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != -341753566) {
                                                                                                            break label1325;
                                                                                                         }

                                                                                                         var167 = m347(var167, 10051369);
                                                                                                         break label1359;
                                                                                                      }

                                                                                                      var167 = 1408425332 ^ var167;
                                                                                                   } else {
                                                                                                      var167 = m347(var167, 1692655211);
                                                                                                   }
                                                                                                } else {
                                                                                                   var167 = m347(var167, 408143693);
                                                                                                }

                                                                                                var101 = (byte)(33121244 ^ var167);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 264969952) {
                                                                                                   break label1302;
                                                                                                }

                                                                                                var167 = 1544819921 ^ var167;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -278153110) {
                                                                                                var167 ^= 1020149189;
                                                                                                if (var12 == (1629702856 ^ var167)) {
                                                                                                   var167 = m347(var167, 1065780114);
                                                                                                } else {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 152720963) {
                                                                                                      break label1307;
                                                                                                   }

                                                                                                   var167 = 840980191 ^ var167;
                                                                                                   if (var17.watchdogAttackWindow == (1392712727 ^ var167)) {
                                                                                                      var167 = m347(var167, 229037389);
                                                                                                   } else {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         != -1743200070) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                  != -1743200070
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               != (213755741 ^ var167)
                                                                                                         );

                                                                                                         int var250 = 1724727068 ^ var167;
                                                                                                         throw new IllegalAccessException("double");
                                                                                                      }

                                                                                                      var167 = 1907368550 ^ var167;
                                                                                                      if (var101 != (582172273 ^ var167)) {
                                                                                                         var167 = 2081879851 ^ var167;
                                                                                                      } else {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                            != 362410889) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                     != 362410889
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                  != (19253884 ^ var167)
                                                                                                            );

                                                                                                            int var249 = 1274027844 ^ var167;
                                                                                                            throw new IllegalAccessException("double");
                                                                                                         }

                                                                                                         var167 = 1936766756 ^ var167;
                                                                                                         if (var49 != (1371769173 ^ var167)) {
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               != -1910748502) {
                                                                                                               do {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                        != -1910748502
                                                                                                                  ) {
                                                                                                                  }
                                                                                                               } while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                     != (1245076751 ^ var167)
                                                                                                               );

                                                                                                               int var248 = 378990405 ^ var167;
                                                                                                               throw new RuntimeException("double");
                                                                                                            }

                                                                                                            var167 = 2017462963 ^ var167;
                                                                                                            if (var18 == (696484838 ^ var167)) {
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                  != 1276911409) {
                                                                                                                  break label1318;
                                                                                                               }

                                                                                                               var167 = 303812016 ^ var167;
                                                                                                               mc.thePlayer.swingItem();
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                  != -591236431) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var167
                                                                                                                           )
                                                                                                                           != -591236431
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                        != (820506347 ^ var167)
                                                                                                                  );

                                                                                                                  int var243 = 349506486 ^ var167;
                                                                                                                  throw new IOException("double");
                                                                                                               }

                                                                                                               var167 = 1698531084 ^ var167;
                                                                                                            } else {
                                                                                                               var167 = m347(var167, 1998998204);
                                                                                                            }
                                                                                                         } else {
                                                                                                            label1107:
                                                                                                            while (true) {
                                                                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                                                                  case 241863639:
                                                                                                                     var167 ^= 258359311;
                                                                                                                     break label1107;
                                                                                                                  case 1239974899:
                                                                                                                     break;
                                                                                                                  case 1488964831:
                                                                                                                  default:
                                                                                                                     break label1313;
                                                                                                                  case 1525256903:
                                                                                                                     break label1107;
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                C135 var97 = this.f470;
                                                                                                EntityLivingBase var164 = target;
                                                                                                var97.runPost(var17, (boolean)var101, var164, var118, var110);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -181515566) {
                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 195966954
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                         == (276496387 ^ var167)) {
                                                                                                         int var251 = 590139241 ^ var167;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               == -181515566
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                               == (1133429968 ^ var167)) {
                                                                                                            var251 = 426737081 ^ var167;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                  == 400576754
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                                  == (1520202691 ^ var167)) {
                                                                                                               var251 = 1293638708 ^ var167;
                                                                                                               throw new IOException("double");
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var167 = 463956983 ^ var167;
                                                                                                break label1305;
                                                                                             }
                                                                                             break label1299;
                                                                                          }

                                                                                          while (true) {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -130355935) {
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                == (979071932 ^ var167)) {
                                                                                                int var221 = 1311748753 ^ var167;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 2032094625
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                      == (1695740744 ^ var167)) {
                                                                                                   var221 = 1494743238 ^ var167;
                                                                                                   throw new IllegalAccessException("double");
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -783520854) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1850683524 ^ var167)
                                                                                       );

                                                                                       int var302 = 583739532 ^ var167;
                                                                                       throw new IOException("double");
                                                                                    }

                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 78865259) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (913488594 ^ var167)) {
                                                                                          int var300 = 1495882593 ^ var167;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 2056715099
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167)
                                                                                                == (872554844 ^ var167)) {
                                                                                             var300 = 1491765318 ^ var167;
                                                                                             throw new RuntimeException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -278153110) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1396897434 ^ var167)) {
                                                                                       int var241 = 856016839 ^ var167;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -490238158
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1586045811 ^ var167)
                                                                                          )
                                                                                        {
                                                                                          var241 = 523361970 ^ var167;
                                                                                          throw new RuntimeException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 68633178) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1955763481 ^ var167)) {
                                                                                    int var298 = 1487872674 ^ var167;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 713378547
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (389446590 ^ var167)) {
                                                                                       var298 = 720540143 ^ var167;
                                                                                       throw new IOException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -755883703) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (953978648 ^ var167)) {
                                                                                 int var294 = 731822012 ^ var167;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -211242240
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1679791322 ^ var167)) {
                                                                                    var294 = 458093391 ^ var167;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1241269629
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1544743044 ^ var167)) {
                                                                                       var294 = 1246265494 ^ var167;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 264969952
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (957181398 ^ var167)) {
                                                                                          var294 = 608127833 ^ var167;
                                                                                          throw new RuntimeException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1191742609) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1866915350 ^ var167)) {
                                                                              int var292 = 1831013493 ^ var167;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1478112752
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1762576554 ^ var167)) {
                                                                                 var292 = 2117684301 ^ var167;
                                                                                 throw new IOException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -670550998) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1074827585 ^ var167)) {
                                                                           int var290 = 1960882293 ^ var167;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1165429902
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1670132078 ^ var167)) {
                                                                              var290 = 796307896 ^ var167;
                                                                              throw new RuntimeException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  blocking = this.f470.isBlockingVisual();
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 672470378) {
                                                                     int var258 = 1073345810 ^ var167;
                                                                     return;
                                                                  }
                                                                  break label1443;
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -2039870911) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1097091888 ^ var167)) {
                                                                     int var265 = 529159691 ^ var167;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -250042992
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (487883915 ^ var167)) {
                                                                        var265 = 1342171986 ^ var167;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1477367114
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (63524631 ^ var167)) {
                                                                           var265 = 95713349 ^ var167;
                                                                           throw new RuntimeException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -595693095) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (2038663667 ^ var167)) {
                                                                  int var269 = 1535900368 ^ var167;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -2085328765
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (645657617 ^ var167)) {
                                                                     var269 = 1873493718 ^ var167;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1256103402
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (628126677 ^ var167)) {
                                                                        var269 = 1477750557 ^ var167;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 730684907
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (986713479 ^ var167)) {
                                                                           var269 = 160690821 ^ var167;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1757352170
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (849458842 ^ var167)) {
                                                                              var269 = 1524982999 ^ var167;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1862961041
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1320039951 ^ var167)) {
                                                                                 var269 = 520675416 ^ var167;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 354369689
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (624071382 ^ var167)) {
                                                                                    var269 = 1325461151 ^ var167;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 152720963
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1724012522 ^ var167)) {
                                                                                       var269 = 1297966216 ^ var167;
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
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -561305448) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (970878228 ^ var167)) {
                                                               int var277 = 390356728 ^ var167;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1367708333
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (246867316 ^ var167)) {
                                                                  var277 = 721462819 ^ var167;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1546677297
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (2035788031 ^ var167)) {
                                                                     var277 = 975563729 ^ var167;
                                                                     throw new IllegalAccessException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 610694995) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1920406506 ^ var167)) {
                                                            int var225 = 689485616 ^ var167;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 853563627
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (333280913 ^ var167)) {
                                                               var225 = 1537435853 ^ var167;
                                                               throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }
                                                   }

                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1576410151) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (638964243 ^ var167));

                                                   int var215 = 1062844277 ^ var167;
                                                   throw new IOException("double");
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -19784751) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (447715908 ^ var167)) {
                                                      int var282 = 582572117 ^ var167;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 2138237810
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (560512209 ^ var167)) {
                                                         var282 = 1904282320 ^ var167;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -673530373
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1829202214 ^ var167)) {
                                                            var282 = 2054044788 ^ var167;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1465056775
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (2117132911 ^ var167)) {
                                                               var282 = 2083070799 ^ var167;
                                                               throw new IOException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1958426175) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (303298294 ^ var167)) {
                                                   int var260 = 752256099 ^ var167;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -914782686
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1479030344 ^ var167)) {
                                                      var260 = 2119691733 ^ var167;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1302814347
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1866577025 ^ var167)) {
                                                         var260 = 586617403 ^ var167;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -129137478) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1959945931 ^ var167));

                                          int var259 = 687202943 ^ var167;
                                          throw new RuntimeException("double");
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -466851750) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (409162737 ^ var167)) {
                                             int var286 = 556270976 ^ var167;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 672470378
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1433047816 ^ var167)) {
                                                var286 = 329283833 ^ var167;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1707717738) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1770734330 ^ var167));

                                    int var256 = 1601899247 ^ var167;
                                    throw new IllegalAccessException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 685108667) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (265611659 ^ var167)) {
                                       int var254 = 1244494092 ^ var167;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 90379666
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (73322011 ^ var167)) {
                                          var254 = 990991118 ^ var167;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1132305936) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1442751755 ^ var167)) {
                                    int var244 = 2110141475 ^ var167;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1276911409
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1451512319 ^ var167)) {
                                       var244 = 479858804 ^ var167;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -2140602464
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (376535177 ^ var167)) {
                                          var244 = 51956456 ^ var167;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1722381163
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (753939727 ^ var167)) {
                                             var244 = 25934057 ^ var167;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1757809078) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (434147398 ^ var167)) {
                                 int var235 = 335273554 ^ var167;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 529190928
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (724894489 ^ var167)) {
                                    var235 = 1889300612 ^ var167;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -850058104
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (615883365 ^ var167)) {
                                       var235 = 97255255 ^ var167;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 578925112
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1469748217 ^ var167)) {
                                          var235 = 68781880 ^ var167;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1872890558
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (507051695 ^ var167)) {
                                             var235 = 894837919 ^ var167;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1623614731
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (655718948 ^ var167)) {
                                                var235 = 1813309290 ^ var167;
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
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -232480264) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1211120159 ^ var167)) {
                              int var229 = 2096827221 ^ var167;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1866477754 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (533066864 ^ var167)) {
                                 var229 = 953488552 ^ var167;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -546775807
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (635922882 ^ var167)) {
                                    var229 = 366508731 ^ var167;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 2033696065) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1001903841 ^ var167)) {
                           int var288 = 796379100 ^ var167;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1320365374 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (58111840 ^ var167)) {
                              var288 = 1998191087 ^ var167;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 992680969) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1947170069 ^ var167)) {
                        int var218 = 1222187959 ^ var167;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -308637071 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (553769242 ^ var167)) {
                           var218 = 817851492 ^ var167;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1301681201 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (248544444 ^ var167)) {
                              var218 = 1747687481 ^ var167;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1613121489) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (102227780 ^ var167)) {
                     int var213 = 1441674053 ^ var167;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -102111816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (33039305 ^ var167)) {
                        var213 = 599806622 ^ var167;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -341753566) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (980515657 ^ var167)) {
                  int var232 = 425246713 ^ var167;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1416956550 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1688461435 ^ var167)) {
                     var232 = 400622792 ^ var167;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -25340728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (799018884 ^ var167)) {
                        var232 = 292085289 ^ var167;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1265425979) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1104680357 ^ var167));

         int var216 = 1494387536 ^ var167;
         throw new IllegalAccessException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1884447914) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 541769564);

         throw new IOException("double");
      }
   }

   private boolean m302() {
      int var9;
      label124: {
         var9 = 288756340;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1984916576) {
            label120: {
               var9 = 1256878599;
               if (!C87.isEating()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1465094202) {
                     break label124;
                  }

                  var9 = 800612372;
                  if (!C87.isUsingBow()) {
                     var9 = m347(var9, 1278523073);
                     break label120;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2109931681) {
                     break label124;
                  }

                  var9 = 117271761;
               } else {
                  var9 = m347(var9, 1276583638);
               }

               if (C358.isUsingItem() != (117271761 ^ var9)) {
                  var9 ^= 210994590;
                  byte var20 = (byte)(175040847 ^ var9);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1400326776) {
                     int var19 = 409622698 ^ var9;
                     return (boolean)var20;
                  }
                  break label124;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 938174088) {
                  break label124;
               }

               var9 = 1701952004 ^ var9;
            }

            byte var4 = (byte)(1670174420 ^ var9);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 476493483) {
               var9 = 38992654 ^ var9;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 228464902) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var8) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
                     case -1033420615:
                        var9 = 857029599 ^ var9;
                        break;
                     case 250703579:
                        var9 = m347(var9, 1787297299);
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1523490368) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                        case 100532490:
                           int var14 = 425550381 ^ var9;
                           return (boolean)var4;
                        case 395209079:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 250703579) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (1439301086 ^ var9));

                           int var13 = 1312806714 ^ var9;
                           throw new RuntimeException("double");
                        case 489278363:
                           return (boolean)var4;
                        case 710520980:
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1984916576) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1355272645 ^ var9)) {
               int var10000 = 1841136946 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 476493483 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1110110863 ^ var9)) {
                  var10000 = 658972335 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1523490368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (2095536035 ^ var9)) {
                     var10000 = 1468262692 ^ var9;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2109931681) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1145603075 ^ var9)) {
            int var15 = 401100837 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 938174088 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (192557650 ^ var9)) {
               var15 = 327787153 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1400326776 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (802676321 ^ var9)) {
                  var15 = 281940720 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1465094202 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (997343471 ^ var9)) {
                     var15 = 278982147 ^ var9;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   private boolean m303() {
      int var15;
      label144: {
         label151: {
            var15 = 605414201;
            label141:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 548346313) {
               var15 = 1528645408;
               if (mc.currentScreen == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -655738622) {
                     break label144;
                  }

                  var15 = 1680780798;
                  if (mc.thePlayer != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 561344499) {
                        break label144;
                     }

                     var15 = 1372866690;
                     if (C87.isHoldingSword()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1901968366) {
                           break label151;
                        }

                        var15 = 1486471361;
                        KeyBinding var8 = mc.gameSettings.keyBindUseItem;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -993130998) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -993130998) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 896209484);

                           throw new RuntimeException("double");
                        }

                        var15 = 932326039;
                        if (var8.isKeyDown()) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1131326279) {
                              break label151;
                           }

                           var15 = 662913191;
                           byte var10 = 1;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1008338233) {
                              var15 = m347(var15, 198204140);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 98643618) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var14) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                                    case -782216943:
                                       var15 = 1264721414 ^ var15;
                                       break;
                                    case 1654182489:
                                       var15 = 1562185327 ^ var15;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1972330205) {
                                 m347(var15, 300068528);
                                 return (boolean)var10;
                              }
                              break label151;
                           }
                           break label141;
                        }

                        var15 = 1929825943;
                     } else {
                        label124:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                              case 243998127:
                                 var15 = 1929825943;
                              case 375936533:
                                 break label124;
                              case 472938280:
                                 break;
                              case 1205260617:
                              default:
                                 break label144;
                           }
                        }
                     }
                  } else {
                     var15 = 1929825943;
                  }
               } else {
                  var15 = m347(var15, 672893367);
               }

               byte var29 = (byte)(1929825943 ^ var15);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1741261637) {
                  int var28 = 329937923 ^ var15;
                  return (boolean)var29;
               }
               break label151;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 548346313) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (928894659 ^ var15)) {
                  int var10000 = 540872944 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1008338233 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (673676940 ^ var15)) {
                     var10000 = 648034597 ^ var15;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1972330205) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1278503771 ^ var15)) {
               int var24 = 1868631290 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1901968366 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1640051934 ^ var15)) {
                  var24 = 1724456498 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1131326279 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (981866323 ^ var15)) {
                     var24 = 167389899 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1741261637 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1594072158 ^ var15)) {
                        var24 = 1697764290 ^ var15;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -782216943) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1574929126 ^ var15)) {
            int var19 = 1495616866 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -655738622 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1989065344 ^ var15)) {
               var19 = 435968379 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 561344499 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1580000873 ^ var15)) {
                  var19 = 295927460 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1654182489 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (694160782 ^ var15)) {
                     var19 = 1028606658 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 90559651 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (424217172 ^ var15)) {
                        var19 = 269125777 ^ var15;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m304(float var1, float var2) {
      int var51;
      label272: {
         label250: {
            label273: {
               label248: {
                  label261: {
                     var51 = 848713550;
                     label220:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1800226191) {
                        var51 = 587315251;
                        EntityLivingBase var3 = target;
                        float var36 = (float)this.attackRange.getValue().doubleValue();
                        if (!C201.isEntityWithinRange(var3, var36)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 403554713) {
                              return false;
                           }
                           break label248;
                        }

                        var51 = 1164483442;
                        if (this.raycast.isEnabled()) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 725932946) {
                              break label261;
                           }

                           var51 = 1840951217;
                           EntityLivingBase var37 = target;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1842707851) {
                              break label273;
                           }

                           var51 = 1384765092;
                           AxisAlignedBB var12 = this.m310(var37);
                           double var48 = this.attackRange.getValue();
                           if (C274.rayTrace(var12, var1, var2, var48) == null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1806781150) {
                                 return false;
                              }
                              break label273;
                           }

                           label242:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                 case 267083092:
                                    var51 = 277822521;
                                    break label242;
                                 case 714708852:
                                 default:
                                    break label250;
                                 case 717879760:
                                    break;
                                 case 1141197481:
                                    break label242;
                              }
                           }
                        } else {
                           var51 = 277822521;
                        }

                        C52 var15 = this.critMode;
                        String var39 = orwygkobzl(m337(), var51);
                        if (var15.is(var39) != (277822521 ^ var51)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -2072387128) {
                              break label272;
                           }

                           var51 ^= 191432002;
                           if (mc.thePlayer.onGround != (468072827 ^ var51)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -550384680) {
                                 var51 = 649291175 ^ var51;
                                 return (boolean)((byte)(1029004508 ^ var51));
                              }
                              break label220;
                           }

                           var51 = m347(var51, 1181185353);
                        } else {
                           label234:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                 case 1414177:
                                    var51 ^= 1292791819;
                                    break label234;
                                 case 838377285:
                                    break;
                                 case 995214681:
                                    break label234;
                                 case 1894157786:
                                 default:
                                    break label261;
                              }
                           }
                        }

                        label257: {
                           C52 var22 = this.critMode;
                           String var40 = orwygkobzl(m339(), var51);
                           if (var22.is(var40) == (1568754738 ^ var51)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -334863982) {
                                 break label273;
                              }

                              var51 ^= 223916803;
                              C52 var25 = this.critMode;
                              String var41 = orwygkobzl(m338(), var51);
                              if (var25.is(var41) == (1356463921 ^ var51)) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                       case 212209335:
                                          var51 ^= 1698002395;
                                          break label257;
                                       case 564047313:
                                       default:
                                          break label272;
                                       case 620360473:
                                          break;
                                       case 1205460493:
                                          break label257;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -2033190518) {
                                 break label220;
                              }

                              var51 ^= 1691502302;
                           } else {
                              label210:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                    case 86695457:
                                       var51 ^= 1770714589;
                                       break label210;
                                    case 194918367:
                                    default:
                                       break label248;
                                    case 328754749:
                                       break label210;
                                    case 2115543412:
                                 }
                              }
                           }

                           C295 var43 = this.criticalSprint;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1604464775) {
                              break label273;
                           }

                           var51 ^= 1142682148;
                           boolean var44 = var43.isEnabled();
                           byte var45 = (byte)(1880116170 ^ var51);
                           if (this.m308(var44, (boolean)var45) != (1880116171 ^ var51)) {
                              var51 = m347(var51, 273943195);
                              byte var76 = (byte)(1615085904 ^ var51);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 35785347) {
                                 int var66 = 1965072966 ^ var51;
                                 return (boolean)var76;
                              }
                              break label250;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -2138939813) {
                              break label273;
                           }

                           var51 ^= 1174192417;
                        }

                        byte var29 = (byte)(904694507 ^ var51);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1352378543) {
                           var51 = 1580251113 ^ var51;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 16440809) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var52) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                                 case -724791496:
                                    var51 = 1602956886 ^ var51;
                                    break;
                                 case 1591863323:
                                    var51 = 785285810 ^ var51;
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 680918410) {
                              int var64 = 1349934247 ^ var51;
                              return (boolean)var29;
                           }
                        }
                        break label273;
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1800226191) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (734545491 ^ var51)) {
                           int var58 = 855752972 ^ var51;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -2033190518 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (462845414 ^ var51)) {
                              var58 = 1769040774 ^ var51;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1423501136 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (948167820 ^ var51)) {
                                 var58 = 1857982364 ^ var51;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -724791496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1424087916 ^ var51)
                                    )
                                  {
                                    var58 = 1627366094 ^ var51;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -550384680
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1853696171 ^ var51)) {
                                       var58 = 798020230 ^ var51;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1591863323) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (789715470 ^ var51)) {
                        int var10000 = 1230021380 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 725932946 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1238785563 ^ var51)) {
                           var10000 = 2065636114 ^ var51;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1785234595 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (867630086 ^ var51)) {
                              var10000 = 111110114 ^ var51;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -357898527 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1999457814 ^ var51)) {
                                 var10000 = 856083785 ^ var51;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 403554713) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (310234309 ^ var51));

               int var75 = 1187906575 ^ var51;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -334863982) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (176192245 ^ var51)) {
                  int var67 = 1680581168 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1604464775 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (741073364 ^ var51)) {
                     var67 = 160533200 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1842707851 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1225947978 ^ var51)) {
                        var67 = 1225450936 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 680918410 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (828713044 ^ var51)) {
                           var67 = 260002618 ^ var51;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1806781150 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1150848321 ^ var51)) {
                              var67 = 882362885 ^ var51;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -2138939813 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (663282610 ^ var51)) {
                                 var67 = 1021812057 ^ var51;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1291800363 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1751756603 ^ var51)
                                    )
                                  {
                                    var67 = 1505093929 ^ var51;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1352378543
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (2128823341 ^ var51)) {
                                       var67 = 1206616159 ^ var51;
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

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 35785347) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (955232796 ^ var51));

         int var65 = 1122109429 ^ var51;
         throw new RuntimeException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -2072387128) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (2128063491 ^ var51));

      int var63 = 619857604 ^ var51;
      throw new IllegalAccessException("double");
   }

   private long m305() {
      int var43 = 1505049063;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -844509382) {
         label119: {
            label129: {
               var43 = 1878779265;
               C52 var4 = this.autoBlockMode;
               String var2 = orwygkobzl(m340(), var43);
               if (var4.is(var2)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 2145332235) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 2145332235) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1070684921
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 301021691
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1158110985
                     );

                     throw new IllegalAccessException();
                  }

                  var43 = 788317508;
                  if (this.f470.isBlockingIntent()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 2011572769) {
                        return 166L;
                     }
                     break label129;
                  }

                  var43 = m347(var43, 101946062);
               } else {
                  label116:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var43)) {
                        case 150496082:
                           var43 = 686774154;
                        case 338059676:
                           break label116;
                        case 699641528:
                           break;
                        case 2142024682:
                        default:
                           break label129;
                     }
                  }
               }

               C52 var12 = this.autoBlockMode;
               String var36 = orwygkobzl(m341(), var43);
               if (var12.is(var36) == (686774154 ^ var43)) {
                  var43 = 1640457489 ^ var43;
                  break label119;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1199225937) {
                  var43 = 1316198930 ^ var43;
                  if (this.f470.isBlockingIntent() != (1721552280 ^ var43)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 887516355) {
                        int var51 = 1171298699 ^ var43;
                        return 0L;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 887516355) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != (579783115 ^ var43));

                     int var50 = 1582738436 ^ var43;
                     throw new IllegalAccessException("double");
                  }

                  var43 = 800390915 ^ var43;
                  break label119;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1199225937) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1774989051 ^ var43)) {
                  int var10000 = 1961318754 ^ var43;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 2088606801 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (2048184311 ^ var43)) {
                     var10000 = 1696828098 ^ var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 2011572769 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (697551605 ^ var43)) {
                        var10000 = 2124724594 ^ var43;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         C52 var20 = this.autoBlockMode;
         String var37 = orwygkobzl(m342(), var43);
         if (var20.is(var37) != (1227371163 ^ var43)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1229034714) {
               int var56 = 722867620 ^ var43;
               return 100L;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1229034714) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != (2012615906 ^ var43));

               int var55 = 113506557 ^ var43;
               throw new IllegalAccessException("double");
            }
         } else {
            var43 = m347(var43, 243410614);
            if (this.f470.isBlockingIntent() == (1202328621 ^ var43)) {
               int var54 = 929815132 ^ var43;
               return this.m309();
            } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1028694378) {
               int var53 = 1747298215 ^ var43;
               double var40 = this.autoBlockCPS.getValue();
               return (long)(1000.0 / var40);
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1028694378) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != (1416319986 ^ var43));

               int var52 = 644613056 ^ var43;
               throw new IOException("double");
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -844509382) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 475468574);

         throw new IOException("double");
      }
   }

   public boolean isBlocking() {
      int var6 = 386621159;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1201998024) {
         return this.f470.isBlockingVisual();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1201998024) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1768526364
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1749637093
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 725609758
         );

         throw new IllegalAccessException();
      }
   }

   public EntityLivingBase getTarget() {
      int var4 = 1597637152;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -103804670) {
         return target;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -46792903) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1934157588
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -103804670
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1041505173
         );

         throw new RuntimeException();
      }
   }

   public boolean isValid(EntityLivingBase var1) {
      int var12;
      label130: {
         var12 = 1846939903;
         label129:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1890617339) {
            var12 = 1207116485;
            if (var1 != null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1066997290) {
                  break label130;
               }

               var12 = 2134604052;
               EntityLivingBase var3 = target;
               if (var1 == var3) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -103036765) {
                     break label129;
                  }

                  var12 = 243881520;
                  List var6 = this.f463;
                  if (var6.contains(var1)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1951052160) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1065423665) {
                           }
                        } while (
                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1003918418
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 510253602
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 586414482
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1951052160
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1689262461
                        );

                        throw new RuntimeException("double");
                     }

                     var12 = 1850753549;
                     byte var8 = 1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1921126507) {
                        var12 = m347(var12, 765294921);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 56484126) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var13) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                              case 510253602:
                                 var12 = 1765193297 ^ var12;
                                 break;
                              case 1065423665:
                                 var12 = 218869619 ^ var12;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1474062505) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1474062505) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != (1958856171 ^ var12));

                              int var17 = 1719092276 ^ var12;
                              throw new RuntimeException("double");
                           }

                           int var10000 = 1437104133 ^ var12;
                           return (boolean)var8;
                        }
                     }
                     break label129;
                  }

                  var12 = m347(var12, 482018034);
               } else {
                  label124:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                        case 109266349:
                           var12 = 305288386;
                           break label124;
                        case 316678267:
                        default:
                           break label129;
                        case 405325863:
                           break;
                        case 563285520:
                           break label124;
                     }
                  }
               }
            } else {
               label113:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                     case 59583476:
                        break label113;
                     case 191321262:
                        var12 = 305288386;
                        break label113;
                     case 1253551479:
                     default:
                        break label130;
                     case 1734830286:
                  }
               }
            }

            byte var23 = (byte)(305288386 ^ var12);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1852660208) {
               int var22 = 1835114962 ^ var12;
               return (boolean)var23;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -103036765) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (258803744 ^ var12)) {
               int var18 = 2001830718 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1852660208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (147963080 ^ var12)) {
                  var18 = 2135214824 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1921126507 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (2095537111 ^ var12)) {
                     var18 = 1836730967 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1890617339 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1213741420 ^ var12)) {
                        var18 = 1095808682 ^ var12;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1066997290) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1569861801);

      throw new IOException("double");
   }

   private boolean m306() {
      int var32 = 583218668;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 370782049) {
         var32 = 1136427037;
         if (C359.INSTANCE.getPlayerStateManager().digging) {
            var32 = 342523058;
            return (boolean)((byte)(342523058 ^ var32));
         } else {
            label150: {
               label120:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 501481706) {
                  var32 = 399254223;
                  C359 var8 = C359.INSTANCE;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1100933512) {
                     break label150;
                  }

                  var32 = 2073510906;
                  if (var8.getPlayerStateManager().placing) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -591781933) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -591781933) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1687478055);

                        throw new RuntimeException("double");
                     }

                     var32 = 342523058;
                     return (boolean)((byte)(342523058 ^ var32));
                  }

                  var32 = 881137702;
                  if (this.f470.isPlayerBlocking()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1540832975) {
                        break label120;
                     }

                     var32 = 917456679;
                     C52 var15 = this.autoBlockMode;
                     String var2 = orwygkobzl(m343(), var32);
                     if (!var15.is(var2)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1250281159) {
                           return false;
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1250281159) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 183168606);

                        throw new RuntimeException("double");
                     }

                     label128:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                           case 166965108:
                              var32 = 1537013894;
                              break label128;
                           case 797246209:
                           default:
                              break label150;
                           case 1932021766:
                              break label128;
                           case 2010649428:
                        }
                     }
                  } else {
                     var32 = m347(var32, 1863966880);
                  }

                  long var19 = this.f466;
                  long var47;
                  if (((var47 = var19 - 0L) == 0L ? 0 : (var47 < 0L ? -1 : 1)) > (1537013894 ^ var32)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -588790734) {
                        var32 = 2055271962 ^ var32;
                        return (boolean)((byte)(555486876 ^ var32));
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 151332090) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (253499568 ^ var32)) {
                           int var41 = 1348789382 ^ var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -588790734 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1560182826 ^ var32)) {
                              var41 = 427518338 ^ var32;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  var32 ^= 1314900375;
                  EntityLivingBase var5 = target;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1374058360) {
                     int var40 = 1424201102 ^ var32;
                     Runnable var28 = () -> {
                        int var59;
                        label186: {
                           label185: {
                              label184: {
                                 var59 = 335860465;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1608083576) {
                                    var59 = 1100955529;
                                    long var41x = this.m305();
                                    this.f466 = var41x;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 217709642) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 217709642) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1301108294);

                                       throw new IOException("double");
                                    }

                                    var59 = 1279296715;
                                    mc.thePlayer.swingItem();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1644439130) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1644439130) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 407951202);

                                       throw new IOException("double");
                                    }

                                    var59 = 913495017;
                                    mc.playerController.callSyncCurrentPlayItem();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1281974455) {
                                       break label184;
                                    }

                                    var59 = 1309399427;
                                    C02PacketUseEntity.Action var5x = C02PacketUseEntity.Action.ATTACK;
                                    C02PacketUseEntity var15x = new C02PacketUseEntity(var5, var5x);
                                    C73.sendPacket(var15x);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1885260826) {
                                       break label184;
                                    }

                                    var59 = 418867280;
                                    WorldSettings.GameType var18 = mc.playerController.getCurrentGameType();
                                    WorldSettings.GameType var43x = WorldSettings.GameType.SPECTATOR;
                                    if (var18 != var43x) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -944029056) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -944029056) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 551484612);

                                          throw new RuntimeException("double");
                                       }

                                       var59 = 342792723;
                                       boolean var6 = mc.thePlayer.isSprinting();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1552625512) {
                                          break label185;
                                       }

                                       var59 = 60636425;
                                       double var7 = mc.thePlayer.motionX;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 485091400) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 485091400) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 295029499);

                                          throw new IOException("double");
                                       }

                                       var59 = 846081800;
                                       double var9 = mc.thePlayer.motionZ;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1821280191) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1501449232) {
                                             }
                                          } while (
                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 863319170
                                                || mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1821280191
                                                || mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 501368958
                                          );

                                          throw new IllegalAccessException("double");
                                       }

                                       var59 = 1782352363;
                                       C358.attackEntity(var5);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1373917019) {
                                          break label185;
                                       }

                                       var59 = 1583323796;
                                       if (this.m307()) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -218311518) {
                                             break label184;
                                          }

                                          var59 = 1073270029;
                                          EntityPlayerSP var34x = mc.thePlayer;
                                          var34x.motionX = var7;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -3774359) {
                                             break label186;
                                          }

                                          var59 = 1810804378;
                                          EntityPlayerSP var36x = mc.thePlayer;
                                          var36x.motionZ = var9;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1601533139) {
                                             break label184;
                                          }

                                          var59 = 65557376;
                                          if (var6) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 524459008) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 524459008) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1186529707);

                                                throw new IOException("double");
                                             }

                                             var59 = 1727704436;
                                             EntityPlayerSP var39x = mc.thePlayer;
                                             boolean var48x = true;
                                             var39x.setSprinting(var48x);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 936733603) {
                                                break label186;
                                             }

                                             var59 = 131785120;
                                          } else {
                                             var59 = m347(var59, 70431264);
                                          }
                                       } else {
                                          var59 = 131785120;
                                       }
                                    } else {
                                       var59 = 131785120;
                                    }

                                    attacking = (boolean)((byte)(131785121 ^ var59));
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1054280960) {
                                       int var66 = 319477726 ^ var59;
                                       return;
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1054280960) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1652177099 ^ var59)) {
                                       int var64 = 1505250605 ^ var59;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1608083576
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1840426300 ^ var59)) {
                                          var64 = 227762304 ^ var59;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1281974455) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (188876517 ^ var59)) {
                                    int var67 = 2099124651 ^ var59;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1601533139
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1448883028 ^ var59)) {
                                       var67 = 336458869 ^ var59;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1885260826
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1505634945 ^ var59)) {
                                          var67 = 1440310147 ^ var59;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -218311518
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1721762198 ^ var59)) {
                                             var67 = 1416839151 ^ var59;
                                             throw new RuntimeException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1552625512) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1150063170 ^ var59)) {
                                 int var62 = 1857067346 ^ var59;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1373917019 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (737649946 ^ var59)) {
                                    var62 = 400828831 ^ var59;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -3774359) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1441651941 ^ var59)) {
                              int var10000x = 1812547580 ^ var59;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 936733603 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (459076875 ^ var59)) {
                                 var10000x = 1595829458 ^ var59;
                                 throw new IOException("double");
                              }
                           }
                        }
                     };
                     return C443.runAttack(var5, var28);
                  }
                  break label150;
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -956394448) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (298182062 ^ var32)) {
                     int var10000 = 776696605 ^ var32;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1540832975 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1014437784 ^ var32)) {
                        var10000 = 645068735 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 501481706 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1626948327 ^ var32)) {
                           var10000 = 569015094 ^ var32;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1374058360) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (182023099 ^ var32)) {
                  int var43 = 1985141958 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1100933512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (2042446881 ^ var32)) {
                     var43 = 113052544 ^ var32;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1554782832 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1769743657 ^ var32)) {
                        var43 = 683932113 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 148927713 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1039427501 ^ var32)) {
                           var43 = 370707401 ^ var32;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 370782049) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 799771807);

         throw new RuntimeException("double");
      }
   }

   private boolean m307() {
      int var13;
      label193: {
         label178: {
            var13 = 218590727;
            label145:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1748725816) {
               var13 = 962739993;
               label166:
               if (this.watchdogKeepSprint.isEnabled()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -888014647) {
                     break label145;
                  }

                  var13 = 1660487003;
                  C295 var5 = this.disableKeepSprintOnKB;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 398994139) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 398994139) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1056854363);

                     throw new RuntimeException("double");
                  }

                  var13 = 1353648526;
                  if (var5.isEnabled()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -2055713678) {
                        break label178;
                     }

                     var13 = 1900723648;
                     if (mc.thePlayer.hurtTime != 0) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                              case 192986862:
                                 var13 = 207521418;
                              case 664560769:
                                 break label166;
                              case 691228296:
                              default:
                                 break label193;
                              case 1219217255:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1974079997) {
                        break label145;
                     }

                     var13 = 1542561280;
                  } else {
                     var13 = m347(var13, 190748558);
                  }

                  byte var30 = (byte)(1542561281 ^ var13);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -544411646) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -544411646) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (1096526906 ^ var13));

                     int var25 = 687350967 ^ var13;
                     throw new IOException("double");
                  }

                  var13 = m347(var13, 138196914);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 39703301) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var14) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                        case -1637266030:
                           var13 = 895127575 ^ var13;
                           break;
                        case -1629325016:
                           var13 = 1967912576 ^ var13;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 884854059) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 884854059) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (442805096 ^ var13));

                        int var24 = 677698950 ^ var13;
                        throw new RuntimeException("double");
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                           case 113611064:
                              int var23 = 1970184792 ^ var13;
                              return (boolean)var30;
                           case 480290441:
                              return (boolean)var30;
                           case 1191655263:
                              break;
                           case 1976190850:
                           default:
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1629325016) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (878506799 ^ var13)) {
                                    int var21 = 659188399 ^ var13;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1614225432
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1256429502 ^ var13)) {
                                       var21 = 1071457599 ^ var13;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                        }
                     }
                  }
               } else {
                  label158:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                        case 254698274:
                           var13 = 207521418;
                           break label158;
                        case 267790604:
                        default:
                           break label178;
                        case 562634004:
                           break label158;
                        case 808136931:
                     }
                  }
               }

               byte var10 = (byte)(207521418 ^ var13);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1660171344) {
                  int var19 = 531078519 ^ var13;
                  return (boolean)var10;
               }
               break label193;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1974079997) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1819411392 ^ var13)) {
                  int var26 = 1982330894 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1748725816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (215284885 ^ var13)) {
                     var26 = 1599246772 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -888014647 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1157762402 ^ var13)) {
                        var26 = 2013956947 ^ var13;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1637266030 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1300082177 ^ var13)) {
                           var26 = 1593062416 ^ var13;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -2055713678) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (455395408 ^ var13));

         int var20 = 1564002078 ^ var13;
         throw new RuntimeException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1660171344) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (360229113 ^ var13));

      int var10000 = 1350151950 ^ var13;
      throw new IOException("double");
   }

   private boolean m308(boolean var1, boolean var2) {
      int var39;
      label344: {
         label310: {
            label309: {
               label308: {
                  var39 = 1320341406;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1972796658) {
                     var39 = 786375128;
                     if (mc.thePlayer.onGround) {
                        var39 = 503634104;
                        return (boolean)((byte)(503634104 ^ var39));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1996033729) {
                        break label308;
                     }

                     var39 = 431127797;
                     EntityPlayerSP var8 = mc.thePlayer;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -845944920) {
                        break label309;
                     }

                     var39 = 2017787232;
                     if (var8.isOnLadder()) {
                        var39 = m347(var39, 1715480024);
                        return (boolean)((byte)(503634104 ^ var39));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1037571325) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1060365798) {
                           }
                        } while (
                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 2127880683
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1037571325
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1983683444
                        );

                        throw new IOException("double");
                     }

                     var39 = 952137730;
                     EntityPlayerSP var11 = mc.thePlayer;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -972832751) {
                        break label310;
                     }

                     var39 = 1467460813;
                     if (var11.isInWater()) {
                        var39 = 503634104;
                        return (boolean)((byte)(503634104 ^ var39));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1145215382) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1145215382) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 637636046);

                        throw new RuntimeException("double");
                     }

                     var39 = 1718488901;
                     EntityPlayerSP var14 = mc.thePlayer;
                     Material var4 = Material.water;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 863009323) {
                        break label309;
                     }

                     var39 = 1169068776;
                     if (var14.isInsideOfMaterial(var4)) {
                        var39 = m347(var39, 1537886800);
                        return (boolean)((byte)(503634104 ^ var39));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 762615618) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 762615618) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1873102313);

                        throw new IOException("double");
                     }

                     var39 = 1358106582;
                     EntityPlayerSP var17 = mc.thePlayer;
                     Potion var33 = Potion.blindness;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -2020049230) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -2020049230) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1533473476);

                        throw new RuntimeException("double");
                     }

                     var39 = 88217477;
                     if (var17.isPotionActive(var33)) {
                        var39 = m347(var39, 457625405);
                        return (boolean)((byte)(503634104 ^ var39));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 705739816) {
                        var39 = 200841420;
                        if (mc.thePlayer.ridingEntity != null) {
                           var39 = m347(var39, 368853108);
                           return (boolean)((byte)(503634104 ^ var39));
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1606731360) {
                           break label344;
                        }

                        var39 = 236149006;
                        if (var2) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1889192048) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1889192048) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 248337481);

                              throw new IllegalAccessException("double");
                           }

                           var39 = 153160926;
                           float var25 = mc.thePlayer.fallDistance;
                           if (!(var25 > 0.0F)) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                    case 28312015:
                                       var39 = 503634104;
                                       return (boolean)((byte)(503634104 ^ var39));
                                    case 636247923:
                                       break;
                                    case 886403339:
                                    default:
                                       break label344;
                                    case 1221447376:
                                       return (boolean)((byte)(503634104 ^ var39));
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1225287408) {
                              break label309;
                           }

                           var39 = 321439156;
                        } else {
                           label297:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                 case 189100696:
                                    var39 = 321439156;
                                    break label297;
                                 case 451956715:
                                 default:
                                    break label309;
                                 case 778128331:
                                    break label297;
                                 case 1624473916:
                              }
                           }
                        }

                        if (var1 != (321439156 ^ var39)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1723454048) {
                              break label309;
                           }

                           var39 ^= 294956040;
                           if (mc.thePlayer.isSprinting() != (45902268 ^ var39)) {
                              label278:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                    case 43032988:
                                       var39 ^= 206311928;
                                       break label278;
                                    case 791008621:
                                       break;
                                    case 873162016:
                                    default:
                                       break label308;
                                    case 1106139951:
                                       break label278;
                                 }
                              }

                              byte var31 = (byte)(250640452 ^ var39);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 2005123616) {
                                 int var48 = 1951096357 ^ var39;
                                 return (boolean)var31;
                              }
                              break label309;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 367218144) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 367218144) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (473670243 ^ var39));

                              int var47 = 1974386139 ^ var39;
                              throw new IOException("double");
                           }

                           var39 ^= 1561720144;
                        } else {
                           label288:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                 case 85912612:
                                    var39 ^= 1283545432;
                                    break label288;
                                 case 152003129:
                                 default:
                                    break label310;
                                 case 795229956:
                                    break label288;
                                 case 1274395904:
                              }
                           }
                        }

                        byte var61 = (byte)(1604951277 ^ var39);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -45291678) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -6792037) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (236429187 ^ var39)) {
                                 int var49 = 1788991649 ^ var39;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -45291678 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (400568463 ^ var39)) {
                                    var49 = 289585588 ^ var39;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        var39 = 128982959 ^ var39;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 179385928) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var38) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                              case -1060365798:
                                 var39 = 717765763 ^ var39;
                                 break;
                              case -6792037:
                                 var39 = m347(var39, 220378195);
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1769079293) {
                           m347(var39, 141203873);
                           return (boolean)var61;
                        }
                        break label308;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -707185909) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1863465063 ^ var39)) {
                        int var10000 = 62395772 ^ var39;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 705739816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (656886797 ^ var39)) {
                           var10000 = 20194672 ^ var39;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1972796658 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1873509915 ^ var39)) {
                              var10000 = 1762055637 ^ var39;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1996033729) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1192824289 ^ var39)) {
                     int var59 = 1313217205 ^ var39;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1769079293 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (768175162 ^ var39)) {
                        var59 = 1699375274 ^ var39;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 863009323) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (6604353 ^ var39)) {
                  int var53 = 1648895853 ^ var39;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -845944920 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1520792082 ^ var39)) {
                     var53 = 1801181072 ^ var39;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 2005123616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (339793 ^ var39)) {
                        var53 = 1485837813 ^ var39;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -265894464 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1299646175 ^ var39)) {
                           var53 = 1680892444 ^ var39;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1723454048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1342420284 ^ var39)) {
                              var53 = 319971139 ^ var39;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1225287408 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1089108376 ^ var39)) {
                                 var53 = 1370264743 ^ var39;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -972832751) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1031209604 ^ var39));

         int var52 = 1146679831 ^ var39;
         throw new RuntimeException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1606731360) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1387230645 ^ var39));

      int var51 = 2090910182 ^ var39;
      throw new RuntimeException("double");
   }

   private long m309() {
      int var54;
      label68: {
         var54 = 1861562273;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 2007596299) {
            var54 = 350740877;
            double var11 = this.minCPS.getValue();
            double var39 = this.maxCPS.getValue();
            double var3 = Math.min(var11, var39);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1489040280) {
               var54 = 684831426;
               double var18 = this.minCPS.getValue();
               double var44 = this.maxCPS.getValue();
               double var5 = Math.max(var18, var44);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1183684113) {
                  break label68;
               }

               var54 = 1184666568;
               double var7 = C415.nextDouble(var3, var5);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 887397954) {
                  break label68;
               }

               var54 = 1830693957;
               if (!(var7 < 0.1)) {
                  return (long)(1000.0 / var7);
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1760649771) {
                  var54 = 1339637277;
                  var7 = 0.1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 2127163626) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 2127163626) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 5519924);

                     throw new IllegalAccessException("double");
                  }

                  return (long)(1000.0 / var7);
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 2007596299) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (364558858 ^ var54)) {
               int var10000 = 791915864 ^ var54;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -508962560 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1824520438 ^ var54)) {
                  var10000 = 201799400 ^ var54;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1489040280 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1633255429 ^ var54)) {
                     var10000 = 1803422703 ^ var54;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1760649771 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (471339941 ^ var54)) {
                        var10000 = 1394569565 ^ var54;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1183684113) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (492359224 ^ var54)) {
            int var59 = 1650802937 ^ var54;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 887397954 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1203572760 ^ var54)) {
               var59 = 338420796 ^ var54;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private AxisAlignedBB m310(EntityLivingBase var1) {
      int var18 = 1670799498;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 481494099) {
         var18 = 1956091300;
         float var6 = var1.getCollisionBorderSize();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1531138781) {
            AxisAlignedBB var9 = var1.getEntityBoundingBox();
            double var11 = var6;
            double var13 = var6;
            double var15 = var6;
            return var9.expand(var11, var13, var15);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1531138781) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1767993197);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 293326904) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1310220293
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 481494099
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 933036918
         );

         throw new RuntimeException();
      }
   }

   private boolean m311() {
      int var7 = 1083010028;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 74145634) {
         var7 = 1373758322;
         C52 var3 = this.rotation;
         String var2 = orwygkobzl(m344(), var7);
         return var3.is(var2);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1894835310) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1058992906
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 74145634
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 113107122
         );

         throw new IllegalAccessException();
      }
   }

   private float m312() {
      int var13 = 249391835;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1995134680) {
         double var6 = this.attackRange.getValue();
         return (float)(var6 + 0.5);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1995134680) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1386804319
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -512837750
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 835976568
         );

         throw new IOException();
      }
   }

   private double m313() {
      int var11 = 779909093;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1944305449) {
         double var6 = this.attackRange.getValue();
         return var6 + 0.5;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1944305449) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 12758151
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -62930152
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1755151258
         );

         throw new IOException();
      }
   }

   private void m314(C108 var1) {
      int var189;
      label474: {
         label473: {
            label472: {
               label471: {
                  label470: {
                     label469: {
                        label468: {
                           label467: {
                              label466: {
                                 label465: {
                                    label484: {
                                       var189 = 1227186365;
                                       label451:
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1227556330) {
                                          var189 = 1282509703;
                                          double var18 = this.rotationSpeed.getValue();
                                          float var10 = (float)(var18 / 2.0);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1670143034) {
                                             break label484;
                                          }

                                          var189 = 229663745;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1837309960) {
                                             break label465;
                                          }

                                          var189 = 1775352101;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1317914923) {
                                             break label466;
                                          }

                                          var189 = 1864045466;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 2027461843) {
                                             break label467;
                                          }

                                          var189 = 401822418;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1080387952) {
                                             break label468;
                                          }

                                          var189 = 1067879664;
                                          C52 var28 = this.noiseMode;
                                          String var3 = orwygkobzl(m345(), var189);
                                          float[] var180;
                                          if (var28.is(var3)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -46897279) {
                                                break label473;
                                             }

                                             var189 = 1334453642;
                                             C311 var68 = this.f471;
                                             byte var109 = 100;
                                             short var136 = 200;
                                             long var111 = C42.getRandomInRange((int)var109, (int)var136);
                                             if (var68.hasTimeElapsed(var111)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 2085694546) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 2085694546) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 774669886);

                                                   throw new IOException("double");
                                                }

                                                var189 = 1423754819;
                                                float var114 = C389.generateYawNoise(1.2F);
                                                this.f472 = var114;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1494863334) {
                                                   break label465;
                                                }

                                                var189 = 1673088825;
                                                float var116 = C389.generatePitchNoise(0.75F);
                                                this.f473 = var116;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 499808715) {
                                                   break label466;
                                                }

                                                var189 = 1044918799;
                                                this.f471.reset();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -230584199) {
                                                   break label472;
                                                }

                                                var189 = 1806126988;
                                             } else {
                                                var189 = m347(var189, 606956038);
                                             }

                                             Vec3 var75 = C389.getHitVec3(target);
                                             float var118 = this.f472;
                                             double var120 = var118 * 0.08F;
                                             float var160 = this.f473;
                                             double var162 = var160 * 0.02F;
                                             float var175 = this.f472;
                                             double var177 = var175 * 0.08F;
                                             Vec3 var182 = var75.addVector(var120, var162, var177);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1564114019) {
                                                break label470;
                                             }

                                             var189 = 460254732 ^ var189;
                                             var180 = C389.getRotationsToVector(var182);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -2041771005) {
                                                break label468;
                                             }

                                             var189 = 1054245304 ^ var189;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1895367106) {
                                                break label467;
                                             }

                                             var189 = m347(var189, 1402803044);

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 153902592) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var187) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                   case -334390560:
                                                      var189 = m347(var189, 2063321368);
                                                      break;
                                                   case 157250888:
                                                      var189 = 1716655341 ^ var189;
                                                      break;
                                                   default:
                                                      throw new IllegalAccessException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1003475491) {
                                                break label465;
                                             }

                                             label459:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                   case 142357402:
                                                      var189 ^= 948468098;
                                                      break label459;
                                                   case 250965156:
                                                      break;
                                                   case 1113229731:
                                                   default:
                                                      break label474;
                                                   case 1307942711:
                                                      break label459;
                                                }
                                             }
                                          } else {
                                             var189 = m347(var189, 176315248);
                                             C52 var31 = this.noiseMode;
                                             String var79 = orwygkobzl(m346(), var189);
                                             if (var31.is(var79) != (891606912 ^ var189)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1457079295) {
                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1457079295) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1845678012 ^ var189)) {
                                                         int var213 = 327824582 ^ var189;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 157250888
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1160617199 ^ var189)) {
                                                            var213 = 1042853 ^ var189;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                var189 = 457790611 ^ var189;
                                                C311 var34 = this.f471;
                                                if (var34.hasTimeElapsed(350L) != (778928915 ^ var189)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1936464025) {
                                                      break label467;
                                                   }

                                                   var189 = 502805152 ^ var189;
                                                   float var83 = C389.generateYawNoise(1.2F);
                                                   this.f476 = var83;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1666347623) {
                                                      break label471;
                                                   }

                                                   var189 = 677579637 ^ var189;
                                                   float var85 = C389.generatePitchNoise(0.75F);
                                                   this.f477 = var85;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -541731280) {
                                                      break label465;
                                                   }

                                                   var189 = 1192749666 ^ var189;
                                                   this.f471.reset();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -418740958) {
                                                      break label451;
                                                   }

                                                   var189 ^= 733756968;
                                                } else {
                                                   var189 = 1496378783 ^ var189;
                                                }

                                                float var86 = this.f474;
                                                float var123 = this.f476;
                                                float var138 = this.f474;
                                                float var124 = var123 - var138;
                                                float var125 = var124 * 0.1F;
                                                float var87 = var86 + var125;
                                                this.f474 = var87;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1158974365) {
                                                   break label451;
                                                }

                                                var189 = 933321810 ^ var189;
                                                float var88 = this.f475;
                                                float var127 = this.f477;
                                                float var141 = this.f475;
                                                float var128 = var127 - var141;
                                                float var129 = var128 * 0.1F;
                                                float var89 = var88 + var129;
                                                this.f475 = var89;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 132224754) {
                                                   break label473;
                                                }

                                                var189 = 1115286743 ^ var189;
                                                Vec3 var43 = C389.getHitVec3(target);
                                                float var91 = this.f474;
                                                double var93 = var91 * 0.08F;
                                                float var144 = this.f475;
                                                double var146 = var144 * 0.02F;
                                                float var166 = this.f474;
                                                double var168 = var166 * 0.08F;
                                                Vec3 var15 = var43.addVector(var93, var146, var168);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 338620488) {
                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 338620488) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (737873803 ^ var189)) {
                                                         int var206 = 44080002 ^ var189;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -272491838
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1145292462 ^ var189)) {
                                                            var206 = 33914708 ^ var189;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                var189 = 733883794 ^ var189;
                                                var180 = C389.getRotationsToVector(var15);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1239391449) {
                                                   break label470;
                                                }

                                                var189 = 1718782274 ^ var189;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 2051790538) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 2051790538) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1460107054 ^ var189));

                                                   int var205 = 1422648022 ^ var189;
                                                   throw new RuntimeException("double");
                                                }

                                                var189 = m347(var189, 1888874224);

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 196829395) {
                                                      throw null;
                                                   }

                                                   throw new IllegalAccessException();
                                                } catch (IllegalAccessException var186) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                      case -173860853:
                                                         var189 = 175420939 ^ var189;
                                                         break;
                                                      case -18570935:
                                                         var189 = 1260142883 ^ var189;
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1509513133) {
                                                   break label474;
                                                }

                                                var189 ^= 724653772;
                                             } else {
                                                var189 = m347(var189, 1170420878);
                                                var180 = C389.getRotations(target);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -2025908109) {
                                                   break label467;
                                                }

                                                var189 = 789995720 ^ var189;
                                             }
                                          }

                                          this.f469 = var180;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -7594446) {
                                             break label469;
                                          }

                                          var189 = 1021821019 ^ var189;
                                          if (this.gcdFix.isEnabled() != (1662403485 ^ var189)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 414325995) {
                                                break label484;
                                             }

                                             var189 = 1184287724 ^ var189;
                                             float[] var52 = this.f469;
                                             byte var96 = (byte)(629180529 ^ var189);
                                             float var131 = var52[var96];
                                             double var148 = Math.random();
                                             float var152 = (float)(var148 - 0.5);
                                             float var132 = var131 + var152;
                                             var52[var96] = var132;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 738476937) {
                                                break label469;
                                             }

                                             var189 = 1481560194 ^ var189;
                                             float[] var54 = this.f469;
                                             byte var97 = (byte)(2110675186 ^ var189);
                                             float var133 = var54[var97];
                                             double var153 = Math.random();
                                             float var157 = (float)(var153 - 0.5);
                                             float var158 = var157 * 2.0F;
                                             float var134 = var133 + var158;
                                             var54[var97] = var134;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -294467685) {
                                                break label484;
                                             }

                                             var189 = 1022479686 ^ var189;
                                          } else {
                                             var189 = m347(var189, 573167144);
                                          }

                                          float[] var56 = this.f469;
                                          byte var98 = (byte)(1094686133 ^ var189);
                                          float var57 = var56[var98];
                                          float[] var100 = this.f469;
                                          byte var135 = (byte)(1094686132 ^ var189);
                                          float var101 = var100[var135];
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 167554474) {
                                             break label470;
                                          }

                                          var189 = 1956450235 ^ var189;
                                          C36.Request var58 = C36.request(var57, var101);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1391144847) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1391144847) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (895292128 ^ var189));

                                             int var222 = 1128070212 ^ var189;
                                             throw new IllegalAccessException("double");
                                          }

                                          var189 = 717477689 ^ var189;
                                          C36.Request var59 = var58.owner(this);
                                          byte var103 = (byte)(526470454 ^ var189);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -83203656) {
                                             var189 = 481275646 ^ var189;
                                             C36.Request var60 = var59.priority(var103);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 511123016) {
                                                break label471;
                                             }

                                             var189 = 1762234511 ^ var189;
                                             C36.Request var61 = var60.speed(var10);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1446746675) {
                                                break label472;
                                             }

                                             var189 ^= 1860186506;
                                             C36.Rotation var181 = C36.submit(var61);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 557454944) {
                                                break label472;
                                             }

                                             var189 = 1795071951 ^ var189;
                                             float var106 = var181.getYaw();
                                             this.f467 = var106;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1993271323) {
                                                var189 = 759260263 ^ var189;
                                                float var108 = var181.getPitch();
                                                this.f468 = var108;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 482724642) {
                                                   int var216 = 509671996 ^ var189;
                                                   return;
                                                }

                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 482724642) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1390092266 ^ var189));

                                                int var215 = 990399047 ^ var189;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                          break label484;
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1227556330) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1641654751 ^ var189)) {
                                             int var210 = 687495787 ^ var189;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -418740958
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (785041553 ^ var189)) {
                                                var210 = 502032009 ^ var189;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1158974365
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1390758215 ^ var189)) {
                                                   var210 = 393776994 ^ var189;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -83203656) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (693073028 ^ var189)) {
                                          int var241 = 544573534 ^ var189;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -294467685
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (715160110 ^ var189)) {
                                             var241 = 1992374043 ^ var189;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 414325995
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (873059648 ^ var189)) {
                                                var241 = 871429415 ^ var189;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1670143034
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (428446250 ^ var189)) {
                                                   var241 = 1536225112 ^ var189;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -18570935
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (987502292 ^ var189)) {
                                                      var241 = 941860666 ^ var189;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1993271323
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1358614432 ^ var189)) {
                                                         var241 = 1800221099 ^ var189;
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
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1003475491) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1089262814 ^ var189)) {
                                       int var237 = 116533312 ^ var189;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -541731280
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (76762717 ^ var189)) {
                                          var237 = 1056745632 ^ var189;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1494863334
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (409480182 ^ var189)) {
                                             var237 = 1183749213 ^ var189;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1837309960
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1652412385 ^ var189)) {
                                                var237 = 384747771 ^ var189;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1317914923) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1125907965 ^ var189)) {
                                    int var235 = 1325872745 ^ var189;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 499808715
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (299070742 ^ var189)) {
                                       var235 = 1726635556 ^ var189;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1895367106) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (370033630 ^ var189)) {
                                 int var231 = 940763233 ^ var189;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 2027461843
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1316648822 ^ var189)) {
                                    var231 = 1068026342 ^ var189;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1936464025
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (111094093 ^ var189)) {
                                       var231 = 84553816 ^ var189;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -2025908109
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (636995523 ^ var189)) {
                                          var231 = 437244550 ^ var189;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1080387952) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1405078707 ^ var189)) {
                              int var229 = 2097713137 ^ var189;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -2041771005 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (97675861 ^ var189)) {
                                 var229 = 1325743758 ^ var189;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 738476937) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (466453437 ^ var189)) {
                           int var227 = 472035949 ^ var189;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -7594446 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1499455163 ^ var189)) {
                              var227 = 1480631396 ^ var189;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 167554474) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1096614329 ^ var189)) {
                        int var223 = 1476642247 ^ var189;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1239391449 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1896752408 ^ var189)) {
                           var223 = 1545697272 ^ var189;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1564114019 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1685839199 ^ var189)) {
                              var223 = 304016212 ^ var189;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -173860853 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (734097069 ^ var189)) {
                                 var223 = 65030019 ^ var189;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1666347623) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1830085445 ^ var189)) {
                     int var220 = 1994403704 ^ var189;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 511123016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (2141653287 ^ var189)) {
                        var220 = 1362368672 ^ var189;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -230584199) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1926530436 ^ var189)) {
                  int var217 = 527191699 ^ var189;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1446746675 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1881564792 ^ var189)) {
                     var217 = 100936741 ^ var189;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 557454944 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1145986614 ^ var189)) {
                        var217 = 1652114716 ^ var189;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 132224754) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (510125577 ^ var189)) {
               int var208 = 1353346835 ^ var189;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -46897279 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (292545723 ^ var189)) {
                  var208 = 1702079646 ^ var189;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1509513133) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1833430206 ^ var189));

      int var10000 = 306138525 ^ var189;
      throw new IOException("double");
   }

   @Override
   public void onMoveInputEvent(C464 var1) {
      int var30;
      label176: {
         label185: {
            var30 = 1093477810;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 157887890) {
               var30 = 743032723;
               label166:
               if (this.isEnabled()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1649294489) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1649294489) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1297338218);

                     throw new RuntimeException("double");
                  }

                  var30 = 688266233;
                  if (mc.thePlayer == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1211162569) {
                        return;
                     }
                     break label185;
                  }

                  var30 = 1784541871;
                  if (this.m311()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1391433083) {
                        break label185;
                     }

                     var30 = 1848643170;
                     if (C31.isActived()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1904243475) {
                           break label166;
                        }

                        var30 = 1977745907;
                        if (!C31.isMovementBypassed()) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1357901925) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1357901925) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1825699334);

                              throw new IOException("double");
                           }

                           var30 = 2022746746;
                           float var11 = C31.getPriority();
                           if (var11 == 1.0F) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -997895213) {
                                 break label176;
                              }

                              var30 = 1391914029;
                              if (C416.isForwardPressed()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1749589654) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1749589654) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 405547696);

                                    throw new RuntimeException("double");
                                 }

                                 var30 = 119337874;
                                 C416.fixStrafe(C31.getSmoothedYaw());
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 954702992) {
                                    break label176;
                                 }

                                 var30 = 631525760;
                              } else {
                                 label154:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                                       case 12467041:
                                          var30 = 631525760;
                                          break label154;
                                       case 311459785:
                                          break;
                                       case 1613129755:
                                          break label154;
                                       case 1651595563:
                                       default:
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1679049242) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1094203100);

                                          throw new RuntimeException("double");
                                    }
                                 }
                              }
                           } else {
                              var30 = 631525760;
                           }
                        } else {
                           var30 = m347(var30, 1346785395);
                        }
                     } else {
                        var30 = 631525760;
                     }
                  } else {
                     var30 = m347(var30, 1341760303);
                  }

                  C135 var16 = this.f470;
                  String var23 = this.autoBlockMode.getMode();
                  if (var16.shouldAutoBlock(var23) == (631525760 ^ var30)) {
                     m347(var30, 1764153795);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 757238785) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 757238785) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (497951843 ^ var30));

                     int var37 = 623330459 ^ var30;
                     throw new IOException("double");
                  }

                  var30 = 49150768 ^ var30;
                  MovementInput var20 = mc.thePlayer.movementInput;
                  byte var24 = (byte)(659139248 ^ var30);
                  var20.jump = (boolean)var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 978146689) {
                     int var36 = 1808474867 ^ var30;
                     return;
                  }
               } else {
                  label173:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                        case 97443557:
                        case 570033397:
                           return;
                        case 296125408:
                        default:
                           break label173;
                        case 609036353:
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1904243475) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (455485009 ^ var30)) {
                  int var33 = 427096674 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 157887890 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1028755587 ^ var30)) {
                     var33 = 276806973 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 978146689 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1529215041 ^ var30)) {
                        var33 = 1263945165 ^ var30;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1391433083) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (408170579 ^ var30)) {
               int var38 = 1042361288 ^ var30;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1211162569 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1065326154 ^ var30)) {
                  var38 = 1771628660 ^ var30;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 954702992) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (2007894978 ^ var30)) {
            int var10000 = 889299377 ^ var30;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -997895213 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (71711703 ^ var30)) {
               var10000 = 634438957 ^ var30;
               throw new RuntimeException("double");
            }
         }
      }
   }

   @Override
   public void onPacketSendEvent(C56 var1) {
      int var12 = 160584750;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1284678000) {
         var12 = 755862185;
         if (this.isEnabled()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1751930185) {
               var12 = 27309422;
               if (mc.thePlayer == null) {
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 218475376) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 218475376) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1013626161);

                  throw new RuntimeException("double");
               }

               var12 = 328719283;
               C135 var8 = this.f470;
               Packet var9 = var1.getPacket();
               var8.onPacketSend(var9);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1665213032) {
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1751930185) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1843108031 ^ var12)) {
                  int var10000 = 241201052 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 2109667707 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1795008337 ^ var12)) {
                     var10000 = 1215111143 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1665213032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1228737604 ^ var12)) {
                        var10000 = 370836398 ^ var12;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1284678000) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 639553498);

         throw new IOException("double");
      }
   }

   @Override
   public void onCancelUseEvent(C153 var1) {
      int var10 = 854993584;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1749985919) {
         var10 = 1360973755;
         if (!this.isEnabled()) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1997111846) {
            var10 = 1455961156;
            if (this.f470.isBlockingIntent()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1237212638) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1237212638) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1588362390);

                  throw new IllegalAccessException("double");
               }

               var10 = 7812045;
               var1.cancel();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 62496360) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 62496360) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 90463750
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 163260368
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 626275122
                  );

                  throw new RuntimeException("double");
               }

               return;
            }

            label66:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                  case 136557451:
                  case 1372523830:
                     return;
                  case 924898284:
                  default:
                     break label66;
                  case 1122293668:
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1997111846) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1599620545 ^ var10)) {
            int var10000 = 1220437271 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1749985919 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1174861434 ^ var10)) {
               var10000 = 1657599039 ^ var10;
               throw new IOException();
            }
         }
      }
   }

   @Override
   public void onClickEvent(C309 var1) {
      int var7 = 101537628;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 812301024) {
         var7 = 175217498;
         if (!this.m315()) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1401739984) {
            var7 = 957201100;
            var1.cancel();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -932325791) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1401739984) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1771595573 ^ var7)) {
            int var10000 = 2108795227 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -932325791 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (479939190 ^ var7)) {
               var10000 = 15977655 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 812301024 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (531359892 ^ var7)) {
                  var10000 = 9721681 ^ var7;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 990367682 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (476828220 ^ var7)) {
                     var10000 = 1522737157 ^ var7;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onClickEventRight(C353 var1) {
      int var9 = 896855668;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1415089247) {
         var9 = 913568252;
         if (this.m303()) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1281388575) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1281388575) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 442661849);

            throw new IllegalAccessException("double");
         }

         var9 = 394488898;
         if (!this.m315()) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1139056112) {
            var9 = 112067307;
            var1.cancel();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 896538456) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 896538456) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2046953529);

               throw new IOException("double");
            }

            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1415089247) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1962672499 ^ var9)) {
            int var10000 = 1267879208 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1139056112 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1717667958 ^ var9)) {
               var10000 = 71068988 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -779635599 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (390775943 ^ var9)) {
                  var10000 = 1192091165 ^ var9;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   @Override
   public void onBlockEvent(C14 var1) {
      int var10 = 1715669393;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 840453259) {
         var10 = 2124751412;
         if (this.isEnabled()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -181857885) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -181857885) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 195348460);

               throw new IllegalAccessException("double");
            }

            var10 = 1293184531;
            if (this.f470.isBlockingIntent()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1755541658) {
                  var10 = 1939581226;
                  var1.cancel();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1663219373) {
                     return;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1206771536) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1030876535 ^ var10)) {
                     int var10000 = 1618281035 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1663219373 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1903920683 ^ var10)) {
                        var10000 = 853076751 ^ var10;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1755541658 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1469669774 ^ var10)) {
                           var10000 = 1193933760 ^ var10;
                           throw new IOException();
                        }
                     }
                  }
               }
            } else {
               m347(var10, 1172952569);
            }
         } else {
            m347(var10, 1985518046);
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 840453259) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 349346420);

         throw new IOException("double");
      }
   }

   private boolean m315() {
      int var15;
      label169: {
         label187: {
            var15 = 91050418;
            label137:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 728403344) {
               var15 = 1107538189;
               if (this.f470.isBlockingIntent()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 270370922) {
                     return true;
                  }
                  break label187;
               }

               var15 = m347(var15, 1551494732);
               if (this.isEnabled() != (511336257 ^ var15)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -204277240) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -204277240) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (521642211 ^ var15));

                     int var22 = 1736701698 ^ var15;
                     throw new IOException("double");
                  }

                  var15 = 1687294815 ^ var15;
                  if (target != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -683515661) {
                        break label187;
                     }

                     var15 ^= 2109935171;
                     if (this.m302() != (120275549 ^ var15)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 962204392) {
                           break label169;
                        }

                        var15 ^= 1935649038;
                        byte var9 = (byte)(1953819474 ^ var15);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1549313381) {
                           break label187;
                        }

                        label151:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                              case 27456388:
                                 var15 ^= 996056978;
                                 break label151;
                              case 52380791:
                              default:
                                 break label169;
                              case 405900215:
                                 break;
                              case 625750123:
                                 break label151;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 157420831) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var14) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                              case -1247848741:
                                 var15 = 1671701357 ^ var15;
                                 break;
                              case 2035525130:
                                 var15 = 1513995639 ^ var15;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1463923280) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1463923280) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (1389958639 ^ var15));

                              int var18 = 1517134359 ^ var15;
                              throw new IOException("double");
                           }
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                              case 148767687:
                                 int var17 = 1147035533 ^ var15;
                                 return (boolean)var9;
                              case 1079850800:
                                 break;
                              case 1982575331:
                              default:
                                 break label137;
                              case 2119527827:
                                 return (boolean)var9;
                           }
                        }
                     }

                     label161:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                           case 112757020:
                              var15 ^= 1596041158;
                           case 280947462:
                              break label161;
                           case 500119822:
                           default:
                              break label187;
                           case 2009312885:
                        }
                     }
                  } else {
                     var15 = m347(var15, 585279877);
                  }
               } else {
                  var15 = 1181792986 ^ var15;
               }

               byte var30 = (byte)(1477109147 ^ var15);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1068028710) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1068028710) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (822036352 ^ var15));

                  int var24 = 485309695 ^ var15;
                  throw new IllegalAccessException("double");
               }

               int var23 = 155415456 ^ var15;
               return (boolean)var30;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 728403344) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (1402007947 ^ var15));

            int var10000 = 703613756 ^ var15;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -683515661) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (56579873 ^ var15)) {
               int var25 = 1093344150 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1247848741 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (617852286 ^ var15)) {
                  var25 = 139184564 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1562268214 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1346573435 ^ var15)) {
                     var25 = 479836459 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1549313381 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1161865273 ^ var15)) {
                        var25 = 1532361779 ^ var15;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 270370922 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (553590559 ^ var15)) {
                           var25 = 2085149436 ^ var15;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1974685222) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (983400349 ^ var15)) {
            int var19 = 786900375 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 2035525130 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (437318630 ^ var15)) {
               var19 = 1498117925 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 962204392 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1257780501 ^ var15)) {
                  var19 = 1772453774 ^ var15;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      int var49;
      label212: {
         label211: {
            var49 = 1636095862;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 203865011) {
               var49 = 2130894592;
               if (!this.isEnabled()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -132712445) {
                     return;
                  }
               } else {
                  label214: {
                     var49 = 440464696;
                     if (!this.esp.isEnabled()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -771249728) {
                           var49 = 1422633335;
                           this.f485 = null;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1503835206) {
                              return;
                           }
                        }
                        break label211;
                     }

                     var49 = 1179158261;
                     C148 var14 = this.f484;
                     C155 var38;
                     if (target != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 843331498) {
                           break label214;
                        }

                        var49 = 2091183469;
                        var38 = C155.FORWARDS;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -450401429) {
                           break label211;
                        }

                        var49 = m347(var49, 1726388824);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49) != 48290996) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var46) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var49)) {
                              case -770459224:
                                 var49 = 484004784 ^ var49;
                                 break;
                              case 1800915818:
                                 var49 = m347(var49, 1274142184);
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 886645800) {
                           break label212;
                        }

                        var49 = m347(var49, 1281948195);
                     } else {
                        var49 = 396344729;
                        var38 = C155.BACKWARDS;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1124209464) {
                           break label211;
                        }

                        var49 = 1257496230;
                     }

                     var14.setDirection(var38);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1470035250) {
                        break label211;
                     }

                     var49 = 1918716395 ^ var49;
                     if (target != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -982205847) {
                           break label212;
                        }

                        var49 = 2119550279 ^ var49;
                        EntityLivingBase var32 = target;
                        this.f485 = var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 937070674) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 937070674) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (1147593553 ^ var49));

                           int var10000 = 820007493 ^ var49;
                           throw new IOException("double");
                        }

                        var49 = 1323548432 ^ var49;
                     } else {
                        var49 = 817265239 ^ var49;
                     }

                     C148 var19 = this.f484;
                     C155 var33 = C155.BACKWARDS;
                     if (var19.finished(var33) != (135851290 ^ var49)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1086810320) {
                           break label211;
                        }

                        var49 = 1567718458 ^ var49;
                        this.f485 = null;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1421047550) {
                           break label214;
                        }

                        var49 = 2091186456 ^ var49;
                     } else {
                        var49 = m347(var49, 567641378);
                     }

                     if (this.f485 == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1315652033) {
                           int var63 = 2111231628 ^ var49;
                           return;
                        }
                        break label211;
                     }

                     label193:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                           case 16633889:
                              var49 ^= 961278652;
                           case 32605924:
                              break label193;
                           case 382980792:
                           default:
                              break label211;
                           case 1516875436:
                        }
                     }

                     this.f482.setColors();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -2076912608) {
                        break label211;
                     }

                     var49 = 907580536 ^ var49;
                     Color var8 = this.f482.getColor1();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 888174561) {
                        var49 = 1372067883 ^ var49;
                        EntityLivingBase var30 = this.f485;
                        float var36 = var1.getTicks();
                        int var39 = var8.getRGB();
                        float var42 = this.f484.getOutput().floatValue();
                        C333.drawCircle(var30, var36, 0.75, var39, var42);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1162824005) {
                           int var62 = 822762798 ^ var49;
                           return;
                        }
                        break label212;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 888174561) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1682429008 ^ var49)) {
                  int var51 = 987653889 ^ var49;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1738608040 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (2117958735 ^ var49)) {
                     var51 = 614293182 ^ var49;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -132712445 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (582008743 ^ var49)) {
                        var51 = 82991477 ^ var49;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 843331498 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (584439233 ^ var49)) {
                           var51 = 1861909525 ^ var49;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1596066398 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1139173437 ^ var49)) {
                              var51 = 1714787041 ^ var49;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 203865011 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (608578055 ^ var49)) {
                                 var51 = 2076670481 ^ var49;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1800915818 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (827804602 ^ var49)) {
                                    var51 = 204779405 ^ var49;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1421047550
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (660615807 ^ var49)) {
                                       var51 = 2116790087 ^ var49;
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
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -771249728) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (137386065 ^ var49)) {
               int var64 = 1640290149 ^ var49;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -450401429 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1914200143 ^ var49)) {
                  var64 = 6117394 ^ var49;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1503835206 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1981285736 ^ var49)) {
                     var64 = 561870579 ^ var49;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 853696458 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (18842434 ^ var49)) {
                        var64 = 1271252447 ^ var49;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1470035250 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1192490619 ^ var49)) {
                           var64 = 764163177 ^ var49;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1086810320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (747426871 ^ var49)) {
                              var64 = 1210673888 ^ var49;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1315652033 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (45413753 ^ var49)) {
                                 var64 = 223510836 ^ var49;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1124209464
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1279344026 ^ var49)) {
                                    var64 = 53644480 ^ var49;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -2076912608
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (785625120 ^ var49)) {
                                       var64 = 1933680052 ^ var49;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -982205847) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (31746347 ^ var49)) {
            int var59 = 1372552080 ^ var49;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 886645800 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1646145036 ^ var49)) {
               var59 = 603498589 ^ var49;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1162824005 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (945645281 ^ var49)) {
                  var59 = 1372131919 ^ var49;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   static {
      f489[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f489[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f489[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f489[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f489[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f489[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f489[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f489[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f489[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f489[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f489[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f489[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f489[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f489[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f489[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(4912057151389359584L).nextInt();
      f486 = 364997590 ^ var3;
   }

   public static String orwygkobzl(byte[] var0, int var1) {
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
         byte[] var28 = f488;
         int var35 = f488.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m323() {
      return new byte[]{
         92, 124, 53, 111, 100, 52, 35, 124, 79, 72, 12, 89, 44, 108, 126, 123, 109, 28, 73, 53, 61, 35, 66, 38, 58, 104, 53, 15, 121, 39, 87, 54, 80, 111
      };
   }

   private static byte[] m324() {
      return new byte[]{-109, -80, 1, 25, 84, 99, 27, 43, 126, 21};
   }

   private static byte[] m325() {
      return new byte[]{-105, -78, 2, 21, 93, 107, 26, 35, 125, 24};
   }

   private static byte[] m326() {
      return new byte[]{-101, -69, 12, 17, 93, 110, 23, 37, 123, 20};
   }

   private static byte[] m327() {
      return new byte[]{-112, -78, 1, 19, 87, 106, 16, 43, 123, 20};
   }

   private static byte[] m328() {
      return new byte[]{-106, -69, 2, 1, 82, 108, 26, 59, 124, 31, 52, 6, 21, 62, 71, 45, 94, 72};
   }

   private static byte[] m329() {
      return new byte[]{-102, -78, 3, 1, 80, 102, 23, 62, 126, 19, 61, 7, 21, 60, 77, 32, 91, 74, 113, 54};
   }

   private static byte[] m330() {
      return new byte[]{-109, -70, 3, 15, 87, 119, 16, 33, 122, 15, 61, 3, 26, 55};
   }

   private static byte[] m331() {
      return new byte[]{-109, -78, 13, 4, 82, 105, 26, 33, 121, 27, 61, 4, 20, 49};
   }

   private static byte[] m332() {
      return new byte[]{-109, -74, 4, 12, 82, 116, 20, 44, 127, 12, 61, 15, 29, 52};
   }

   private static byte[] m333() {
      return new byte[]{-109, -69, 7, 13, 93, 100, 19, 59, 119, 26, 61, 9, 30, 61, 71, 37, 93, 72, 113, 54};
   }

   private static byte[] m334() {
      return new byte[]{-105, -79, 1, 16, 84, 109, 26, 33, 122, 24};
   }

   private static byte[] m335() {
      return new byte[]{-107, -70, 4, 8, 92, 103, 26, 58, 127, 28, 53, 0, 28, 48, 76, 45, 95, 75};
   }

   private static byte[] m336() {
      return new byte[]{-102, -76, 3, 14, 93, 101, 22, 61, 122, 19, 59, 7, 26, 49, 78, 33, 88, 78};
   }

   private static byte[] m337() {
      return new byte[]{-112, -76, 2, 25, 86, 105, 22, 60, 126, 23, 59, 15, 20, 50};
   }

   private static byte[] m338() {
      return new byte[]{-109, -80, 0, 31, 80, 109, 16, 55, 125, 26, 61, 15};
   }

   private static byte[] m339() {
      return new byte[]{-109, -74, 3, 25, 83, 110, 23, 57, 124, 29, 61, 13, 26, 56};
   }

   private static byte[] m340() {
      return new byte[]{-109, -69, 2, 0, 83, 98, 26, 58, 121, 30, 61, 9, 27, 48, 73, 35, 84, 73, 127, 50};
   }

   private static byte[] m341() {
      return new byte[]{-108, -69, 3, 15, 83, 97, 18, 61, 123, 29, 52, 7, 27, 63, 74, 37, 88, 79};
   }

   private static byte[] m342() {
      return new byte[]{-109, -79, 7, 16, 87, 122, 18, 61, 121, 18, 61, 19, 30, 62, 77, 32, 92, 13, 127, 52};
   }

   private static byte[] m343() {
      return new byte[]{-101, -78, 2, 13, 81, 99, 21, 37, 118, 24, 61, 2, 24, 53, 72, 44};
   }

   private static byte[] m344() {
      return new byte[]{-109, -80, 2, 15, 83, 104, 27, 35, 125, 31, 61, 4, 27, 43};
   }

   private static byte[] m345() {
      return new byte[]{-109, -77, 3, 11, 92, 109, 26, 43, 121, 12};
   }

   private static byte[] m346() {
      return new byte[]{-102, -70, 4, 20, 84, 109, 26, 56, 125, 3, 53, 13, 26, 15, 72, 43, 92, 67};
   }

   private static int m347(int var0, int var1) {
      return var0 ^ var1;
   }
}
