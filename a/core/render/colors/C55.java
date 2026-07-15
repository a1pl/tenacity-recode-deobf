package a.core.render.colors;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.script.ScriptEngine;
import javax.script.ScriptException;
import javax.script.SimpleBindings;
import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.NashornScriptEngineFactory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C55 implements C387 {
   private final ArrayList<C41> f292;
   private String f293;
   private String f294;
   private String f295;
   private final File f296;
   private final HashMap<String, JSObject> f297;
   private C160 f298;
   private boolean f299;
   private boolean f300;
   private static int f301;
   private transient int f302;
   private static byte[] f303 = m207();
   private static String[] f304 = new String[15];

   public C55(File var1) throws ScriptException {
      int var116 = 783530950;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var116)) {
            case 31392963:
            case 175904124:
               this.f302 = 365132685 ^ f301;
               ArrayList var3 = new ArrayList();
               this.f292 = var3;
               HashMap var64 = new HashMap();
               this.f297 = var64;
               this.f299 = false;
               this.f300 = true;
               this.f296 = var1;
               NashornScriptEngineFactory var15 = new NashornScriptEngineFactory();
               C265 var68 = new C265();
               ScriptEngine var7 = var15.getScriptEngine(var68);
               SimpleBindings var18 = new SimpleBindings();
               C352 var89 = new C352();
               var18.put("notification", var89);
               C67 var90 = new C67();
               var18.put("client", var90);
               C376 var91 = new C376();
               var18.put("player", var91);
               C175 var92 = new C175();
               var18.put("packet", var92);
               C204 var93 = new C204();
               var18.put("render", var93);
               C104 var94 = new C104();
               var18.put("world", var94);
               C188 var95 = new C188();
               var18.put("user", var95);
               C205 var96 = new C205();
               var18.put("font", var96);
               C112 var97 = new C112();
               var18.put("potion", var97);
               C55.InitializeScript var98 = new C55.InitializeScript();
               var18.put("initScript", var98);
               C55.ColorConstructor var99 = new C55.ColorConstructor();
               var18.put("color", var99);
               C267 var100 = new C267();
               var18.put("facing", var100);
               C235 var101 = new C235();
               var18.put("action", var101);
               C380 var102 = new C380();
               var18.put("stats", var102);
               C55.CreateDrag var103 = new C55.CreateDrag();
               var18.put("createDrag", var103);
               var7.setBindings(var18, 200);
               String var9 = C410.readFile(var1);
               var7.eval(var9);
               if (this.f293 != null && this.f294 != null) {
                  var116 = 1349919650;
                  if (this.f295 != null) {
                     var116 = m225(var116, 1249635119);
                     String var87 = this.f293;
                     String var106 = this.f295;
                     String var109 = this.f294;
                     this.m187(var87, var106, var109, var1);
                     var116 = 404604976 ^ var116;
                     var7.eval(var9);
                     int var10000 = 1897024241 ^ var116;
                     return;
                  }
               }

               ScriptException var63 = new ScriptException("Script is missing name, author, or description");
               throw var63;
            case 1466556265:
            default:
               throw new RuntimeException();
            case 1600022491:
         }
      }
   }

   public void overrideReload() {
      int var8 = 1354801233;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -2046492022) {
         var8 = 1843857108;
         boolean var2 = false;
         this.f300 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1865954979) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1865954979) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 180683644);

            throw new RuntimeException("double");
         }

         var8 = 1593832638;
         C160 var4 = this.f298;
         boolean var5 = false;
         var4.setReloadable(var5);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -134240782) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -2046492022) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1972235755 ^ var8)) {
            int var10000 = 1036570983 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 963092891 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (675368032 ^ var8)) {
               var10000 = 1947771 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -134240782 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1544611482 ^ var8)) {
                  var10000 = 597275188 ^ var8;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   private void m187(String var1, String var2, String var3, File var4) {
      int var21 = 266730047;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 2133840376) {
         var21 = 1205656677;
         HashMap var18 = this.f297;
         C160 var6 = new C160(var1, var2, var18, var3, var4);
         this.f298 = var6;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1055318826) {
            var21 = 2029660541;
            ArrayList var13 = this.f292;
            Consumer var16 = var1x -> {
               int var10 = 1612496418;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 15069459) {
                  C160 var6x = this.f298;
                  C41[] var7 = new C41[1];
                  byte var4x = 0;
                  var7[var4x] = var1x;
                  var6x.addSettings(var7);
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -94141384) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 45797505
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 15069459
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1876752044
                  );

                  throw new IOException();
               }
            };
            var13.forEach(var16);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -942584853) {
               var21 = 1535474025;
               boolean var17 = true;
               this.f299 = var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -601109686) {
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -942584853) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1762928683 ^ var21)) {
                  int var10000 = 241550817 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -601109686 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (729764736 ^ var21)) {
                     var10000 = 488960015 ^ var21;
                     throw new IllegalAccessException();
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1055318826) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1319860546);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 2133840376) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1858453707);

         throw new IOException("double");
      }
   }

   public C295 booleanSetting(String var1, boolean var2) {
      int var31 = 1979933729;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1340399349) {
         var31 = 173342371;
         if (this.f299) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1386738968) {
               var31 = 871612977;
               Stream var16 = this.f298.getSettingsList().stream();
               Predicate var24 = var0 -> {
                  int var5 = 1258873862;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1481056306) {
                     return var0 instanceof C295;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1481056306) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1020436800
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 591141312
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1433817237
                     );

                     throw new RuntimeException();
                  }
               };
               Stream var17 = var16.filter(var24);
               Function var25 = var0 -> {
                  int var5 = 1706136170;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 764187475) {
                     return (C295)var0;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 764187475) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1712831031
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1309398610
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 820772195
                     );

                     throw new RuntimeException();
                  }
               };
               Stream var18 = var17.map(var25);
               Predicate var27 = var1x -> {
                  int var8x = 96377018;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == 771016144) {
                     String var4 = var1x.name;
                     return var4.equals(var1);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != -1408139200) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 61371585
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 771016144
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 1250947789
                     );

                     throw new IOException();
                  }
               };
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1617030775) {
                  var31 = 1341458113;
                  Optional var20 = var18.filter(var27).findFirst();
                  C295 var22 = (C295)var20.orElse(null);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 2141730314) {
                     return var22;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 2141730314) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1129987737);

                  throw new RuntimeException("double");
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1386738968) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1474236218 ^ var31)) {
                  int var38 = 152423961 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1617030775 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1786655907 ^ var31)) {
                     var38 = 62674460 ^ var31;
                     throw new IOException("double");
                  }
               }
            }
         }

         var31 = 909650606;
         C295 var8 = new C295(var1, var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1312729743) {
            var31 = 1428348739;
            ArrayList var10 = this.f292;
            var10.add(var8);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1458111974) {
               return var8;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1458111974) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1160139663 ^ var31)) {
            int var10000 = 630724071 ^ var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1312729743 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (341610634 ^ var31)) {
               var10000 = 606641100 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 2097581512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1927493057 ^ var31)) {
                  var10000 = 477006598 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1808719079 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (723976332 ^ var31)) {
                     var10000 = 1739869296 ^ var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1340399349 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1042228225 ^ var31)) {
                        var10000 = 59126571 ^ var31;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   public C52 modeSetting(String var1, String var2, String... var3) {
      int var34;
      label65: {
         var34 = 649741089;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 902961417) {
            var34 = 1694813739;
            if (this.f299) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 673608027) {
                  break label65;
               }

               var34 = 51166011;
               Stream var14 = this.f298.getSettingsList().stream();
               Predicate var5 = var0 -> {
                  int var5x = 1546399230;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) == -513708046) {
                     return var0 instanceof C52;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != -170247960) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1882904315
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != -513708046
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 603858044
                     );

                     throw new RuntimeException();
                  }
               };
               Stream var15 = var14.filter(var5);
               Function var26 = var0 -> {
                  int var5x = 676253795;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) == 1115063065) {
                     return (C52)var0;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != -425919160) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 548568968
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1115063065
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 676157276
                     );

                     throw new RuntimeException();
                  }
               };
               Stream var16 = var15.map(var26);
               Predicate var28 = var1x -> {
                  int var8 = 392118487;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1158019400) {
                     String var4 = var1x.name;
                     return var4.equals(var1);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1412205654) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 552253325
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1158019400
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 497900407
                     );

                     throw new IllegalAccessException();
                  }
               };
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 409328088) {
                  var34 = 1148427946;
                  Optional var18 = var16.filter(var28).findFirst();
                  C52 var20 = (C52)var18.orElse(null);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 597488978) {
                     return var20;
                  }
               }
            } else {
               var34 = 275758148;
               C52 var21 = new C52(var1, var2, var3);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -2088902112) {
                  break label65;
               }

               var34 = 921918343;
               ArrayList var23 = this.f292;
               var23.add(var21);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1214587847) {
                  return var21;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 2012608617) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1193508344 ^ var34)) {
               int var10000 = 213442813 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 902961417 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (526950897 ^ var34)) {
                  var10000 = 359783473 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1214587847 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1460243624 ^ var34)) {
                     var10000 = 930640862 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -2127222199 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (147582286 ^ var34)) {
                        var10000 = 144615387 ^ var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 409328088 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1829441331 ^ var34)) {
                           var10000 = 684743908 ^ var34;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 597488978 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1296569589 ^ var34)) {
                              var10000 = 944084543 ^ var34;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 673608027) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1293672739 ^ var34)) {
            int var40 = 1093130225 ^ var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -2088902112 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1298958202 ^ var34)) {
               var40 = 1759498271 ^ var34;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public C60 numberSetting(String var1, float var2, float var3, float var4, float var5) {
      int var44 = 584633472;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 382100481) {
         var44 = 55213632;
         if (this.f299) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 441709056) {
               var44 = 2073230500;
               Stream var18 = this.f298.getSettingsList().stream();
               Predicate var7 = var0 -> {
                  int var5x = 105378779;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) == 843030232) {
                     return var0 instanceof C60;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 843030232) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1223678393
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1653490690
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1416302348
                     );

                     throw new IOException();
                  }
               };
               Stream var19 = var18.filter(var7);
               Function var30 = var0 -> {
                  int var5x = 974383982;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) == -794862735) {
                     return (C60)var0;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != -794862735) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 2020659604
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != -1922844280
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 798132913
                     );

                     throw new IOException();
                  }
               };
               Stream var20 = var19.map(var30);
               Predicate var32 = var1x -> {
                  int var8 = 867986033;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1646046327) {
                     String var4x = var1x.name;
                     return var4x.equals(var1);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1646046327) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 863203459
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1282231536
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1513365526
                     );

                     throw new IllegalAccessException();
                  }
               };
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -594025181) {
                  var44 = 1633429336;
                  Optional var22 = var20.filter(var32).findFirst();
                  C60 var24 = (C60)var22.orElse(null);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 182532803) {
                     return var24;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 182532803) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (234018873 ^ var44)) {
                     int var51 = 2006444409 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -594025181 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1312183163 ^ var44)) {
                        var51 = 1834652492 ^ var44;
                        throw new RuntimeException("double");
                     }
                  }
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -384114831) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1892166807
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 441709056
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 172068987
               );

               throw new IllegalAccessException();
            }
         } else {
            var44 = m225(var44, 1684424445);
            double var35 = var2;
            double var37 = var4;
            double var39 = var3;
            double var41 = var5;
            C60 var25 = new C60(var1, var35, var37, var39, var41);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 962708971) {
               var44 ^= 227932863;
               ArrayList var27 = this.f292;
               var27.add(var25);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1439567891) {
                  int var50 = 1948997392 ^ var44;
                  return var25;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 962708971) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1486549150 ^ var44)) {
                  int var10000 = 656316702 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -191584112 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1315224057 ^ var44)) {
                     var10000 = 1252696366 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1439567891 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1898517788 ^ var44)) {
                        var10000 = 1915318719 ^ var44;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 382100481) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1874241983);

         throw new IOException("double");
      }
   }

   public C96 colorSetting(String var1, Color var2) {
      int var31 = 1464647291;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1167723558) {
         var31 = 110377473;
         if (this.f299) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 883019784) {
               var31 = 177621194;
               Stream var12 = this.f298.getSettingsList().stream();
               Predicate var4 = var0 -> {
                  int var5 = 434374549;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -819970904) {
                     return var0 instanceof C96;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -819970904) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1580553168
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 509457745
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 24540540
                     );

                     throw new IOException();
                  }
               };
               Stream var13 = var12.filter(var4);
               Function var24 = var0 -> {
                  int var5 = 675002359;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1105051577) {
                     return (C96)var0;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1105051577) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1603229412
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -193462751
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 295831093
                     );

                     throw new RuntimeException();
                  }
               };
               Stream var14 = var13.map(var24);
               Predicate var26 = var1x -> {
                  int var8 = 1154700440;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 647668930) {
                     String var4x = var1x.name;
                     return var4x.equals(var1);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1770461016) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1876827694
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 647668930
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1818706231
                     );

                     throw new RuntimeException();
                  }
               };
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1420969552) {
                  var31 = 1955923269;
                  Optional var16 = var14.filter(var26).findFirst();
                  C96 var18 = (C96)var16.orElse(null);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1532483029) {
                     return var18;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1532483029) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 700829395);

                     throw new IllegalAccessException("double");
                  }
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1420969552) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 502621041);

                  throw new RuntimeException("double");
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 883019784) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1228468467);

               throw new RuntimeException("double");
            }
         } else {
            var31 = 1663667686;
            C96 var19 = new C96(var1, var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 424439603) {
               var31 = 268919247;
               ArrayList var21 = this.f292;
               var21.add(var19);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -2143613320) {
                  return var19;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -2143613320) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (447098842 ^ var31)) {
                  int var10000 = 727074340 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 424439603 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1091000655 ^ var31)) {
                     var10000 = 1190670163 ^ var31;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -425675309) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1515010237
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1167723558
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 482973624
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1932645537
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 481618165
         );

         throw new RuntimeException();
      }
   }

   public C466 stringSetting(String var1, String var2) {
      int var31 = 1435043376;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1404554878) {
         var31 = 973300518;
         if (!this.f299) {
            var31 = m225(var31, 2070897809);
            C466 var19 = new C466(var1, var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 190856634) {
               var31 = 1152359270 ^ var31;
               ArrayList var21 = this.f292;
               var21.add(var19);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 773645960) {
                  int var40 = 796947293 ^ var31;
                  return var19;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 773645960) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (260262609 ^ var31));

               int var39 = 647175548 ^ var31;
               throw new RuntimeException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 190856634) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (1159218780 ^ var31));

            int var38 = 403463979 ^ var31;
            throw new RuntimeException("double");
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -803530447) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1377795169) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1531358649
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -803530447
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 294263962
            );

            throw new IOException("double");
         }

         var31 = 48039725;
         Stream var12 = this.f298.getSettingsList().stream();
         Predicate var4 = var0 -> {
            int var5 = 575222356;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 306811553) {
               return var0 instanceof C466;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1146453520) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1584352796
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 306811553
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1812586573
               );

               throw new IllegalAccessException();
            }
         };
         Stream var13 = var12.filter(var4);
         Function var24 = var0 -> {
            int var5 = 645817498;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 871572689) {
               return (C466)var0;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 871572689) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1063765561
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 627103954
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 697727002
               );

               throw new IllegalAccessException();
            }
         };
         Stream var14 = var13.map(var24);
         Predicate var26 = var1x -> {
            int var8 = 890634615;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1464857671) {
               String var4x = var1x.name;
               return var4x.equals(var1);
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -907397055) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1901773462
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1464857671
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1397399373
               );

               throw new IllegalAccessException();
            }
         };
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 384317800) {
            var31 = 1823107950;
            Optional var16 = var14.filter(var26).findFirst();
            C466 var18 = (C466)var16.orElse(null);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1699961715) {
               return var18;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1699961715) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (790442877 ^ var31)) {
            int var10000 = 2111502515 ^ var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 384317800 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (602389410 ^ var31)) {
               var10000 = 1932175130 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1404554878 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (782195871 ^ var31)) {
                  var10000 = 53474208 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1911306633 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1638257955 ^ var31)) {
                     var10000 = 805813800 ^ var31;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public C214 multiBoolSetting(String var1, String... var2) {
      int var31;
      label81: {
         var31 = 1758379691;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1182135643) {
            var31 = 575575589;
            if (this.f299) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 309637417) {
                  break label81;
               }

               var31 = 1221922252;
               Stream var16 = this.f298.getSettingsList().stream();
               Predicate var24 = var0 -> {
                  int var5 = 756089396;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1753747873) {
                     return var0 instanceof C214;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1753747873) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1954015056
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -963000302
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 243599529
                     );

                     throw new RuntimeException();
                  }
               };
               Stream var17 = var16.filter(var24);
               Function var25 = var0 -> {
                  int var5 = 876338633;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1579225527) {
                     return (C214)var0;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1579225527) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1608093790
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1524717464
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 605919394
                     );

                     throw new IOException();
                  }
               };
               Stream var18 = var17.map(var25);
               Predicate var27 = var1x -> {
                  int var8x = 1756092625;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == 1163839115) {
                     String var4 = var1x.name;
                     return var4.equals(var1);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 1163839115) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 1628198580
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != -2111949807
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 954746169
                     );

                     throw new IOException();
                  }
               };
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1185443426) {
                  var31 = 357486834;
                  Optional var20 = var18.filter(var27).findFirst();
                  C214 var22 = (C214)var20.orElse(null);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1435072624) {
                     return var22;
                  }
                  break label81;
               }
            } else {
               label80: {
                  label73:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31)) {
                        case 41443497:
                           var31 = 214794219;
                           break label73;
                        case 891525879:
                        default:
                           break label80;
                        case 1006874554:
                           break;
                        case 2105931825:
                           break label73;
                     }
                  }

                  C214 var8 = new C214(var1, var2);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1718353752) {
                     var31 ^= 37075008;
                     ArrayList var10 = this.f292;
                     var10.add(var8);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 2009480536) {
                        int var10000 = 1412548681 ^ var31;
                        return var8;
                     }
                     break label81;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1718353752) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (2066434846 ^ var31)) {
               int var32 = 1986704208 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1185443426 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1140862959 ^ var31)) {
                  var32 = 1022130877 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1182135643 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1021081722 ^ var31)) {
                     var32 = 49820957 ^ var31;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1435072624) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (2097355285 ^ var31)) {
            int var35 = 1273571239 ^ var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 309637417 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (937308675 ^ var31)) {
               var35 = 683463148 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1086721041 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1358117239 ^ var31)) {
                  var35 = 247924310 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -699891950 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1363316663 ^ var31)) {
                     var35 = 1249873151 ^ var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 2009480536 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1494222503 ^ var31)) {
                        var35 = 794931387 ^ var31;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   public void onAttack(JSObject var1) {
      int var9 = 1793626692;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1464111651) {
         var9 = 2081112174;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m208(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -530971789) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -530971789) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1643054074 ^ var9)) {
            int var10000 = 1600582748 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1464111651 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (88044884 ^ var9)) {
               var10000 = 2034976962 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 69274216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1155874342 ^ var9)) {
                  var10000 = 1435128151 ^ var9;
                  throw new IOException();
               }
            }
         }
      }
   }

   public void onRenderModel(JSObject var1) {
      int var9 = 1935680321;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1694426613) {
         var9 = 1337607798;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m209(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2110927794) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1694426613) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (398774512 ^ var9)) {
            int var10000 = 735385957 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2110927794 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1858468869 ^ var9)) {
               var10000 = 896003363 ^ var9;
               throw new IllegalAccessException();
            }
         }
      }
   }

   public void onRender2D(JSObject var1) {
      int var9 = 455473685;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -651177816) {
         var9 = 1122800364;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m210(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 392468322) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 392468322) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1034143836 ^ var9)) {
            int var10000 = 593775972 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -651177816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (197498781 ^ var9)) {
               var10000 = 394141890 ^ var9;
               throw new IllegalAccessException();
            }
         }
      }
   }

   public void onRender3D(JSObject var1) {
      int var9 = 1418006870;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1540846926) {
         var9 = 1692064371;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m211(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 651613083) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 651613083) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1204098630);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -413126205) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1711520688
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1540846926
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2097593054
         );

         throw new RuntimeException();
      }
   }

   public void onMotion(JSObject var1) {
      int var9 = 739233007;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1618896761) {
         var9 = 1828446598;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m212(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1742670899) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1742670899) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1020165834 ^ var9)) {
            int var10000 = 1437417498 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 955420849 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (550033758 ^ var9)) {
               var10000 = 1577345662 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1618896761 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1825697212 ^ var9)) {
                  var10000 = 1677689290 ^ var9;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public void onTick(JSObject var1) {
      int var9 = 1402097958;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1668118222) {
         var9 = 1686062328;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m213(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 603596739) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 603596739) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (2010416759 ^ var9)) {
            int var10000 = 1433557307 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1452972613 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1751958164 ^ var9)) {
               var10000 = 1655256299 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1668118222 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (740915720 ^ var9)) {
                  var10000 = 1575518536 ^ var9;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void onMove(JSObject var1) {
      int var9 = 1774413556;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1310406563) {
         var9 = 1733895309;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m214(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 986260587) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 986260587) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1652541216);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1310406563) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 517045506
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -396558718
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1711007654
         );

         throw new IllegalAccessException();
      }
   }

   public void onPacketSend(JSObject var1) {
      int var9 = 2115903729;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -252639349) {
         var9 = 1098337988;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m215(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 196769314) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1054222634) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1689280339
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 196769314
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1712855079
            );

            throw new RuntimeException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -252639349) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2037879471);

         throw new IOException("double");
      }
   }

   public void onPacketReceive(JSObject var1) {
      int var9 = 555395309;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 148195177) {
         var9 = 471836011;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m216(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -520279208) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1274553435) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1585314775 ^ var9)) {
            int var10000 = 1268501734 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -520279208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (423844686 ^ var9)) {
               var10000 = 957574943 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 148195177 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (949296535 ^ var9)) {
                  var10000 = 1369113697 ^ var9;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void onShader(JSObject var1) {
      int var9 = 36351515;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 290812120) {
         var9 = 1155096879;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m217(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 650840442) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 650840442) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (156731999 ^ var9)) {
            int var10000 = 743794201 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -528375550 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1966884330 ^ var9)) {
               var10000 = 666365561 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 290812120 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1763811970 ^ var9)) {
                  var10000 = 957823560 ^ var9;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public void onChatReceived(JSObject var1) {
      int var9 = 648939711;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 896550393) {
         var9 = 1127815716;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m218(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 432591138) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 896550393) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (124734071 ^ var9)) {
            int var10000 = 1065282544 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 432591138 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1409983418 ^ var9)) {
               var10000 = 279104183 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -156591472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1802481439 ^ var9)) {
                  var10000 = 2069217604 ^ var9;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void onPlayerSendMessage(JSObject var1) {
      int var9 = 490629754;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -369929264) {
         var9 = 26367858;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m219(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 210942864) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -369929264) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1072451930 ^ var9)) {
            int var10000 = 1181992135 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 210942864 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1304941120 ^ var9)) {
               var10000 = 1395729909 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -712132384 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (634318027 ^ var9)) {
                  var10000 = 116645331 ^ var9;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public void onWorldLoad(JSObject var1) {
      int var9 = 224938751;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1799510008) {
         var9 = 1415244537;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m220(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1562945590) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 449219433) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 518808083
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1562945590
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 224078373
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1799510008) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 583772294);

         throw new RuntimeException("double");
      }
   }

   public void onSafeWalk(JSObject var1) {
      int var9 = 1387643610;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1783753006) {
         var9 = 1222937280;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m221(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1193563650) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1193563650) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (194292174 ^ var9)) {
            int var10000 = 1926868645 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1783753006 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (815162163 ^ var9)) {
               var10000 = 1237862835 ^ var9;
               throw new IOException();
            }
         }
      }
   }

   public void onCustomBlockRender(JSObject var1) {
      int var9 = 1874334977;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2109777931) {
         var9 = 1290988266;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m222(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1737971538) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1737971538) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (882552974 ^ var9)) {
            int var10000 = 1994675515 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2109777931 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1835582595 ^ var9)) {
               var10000 = 493725495 ^ var9;
               throw new IllegalAccessException();
            }
         }
      }
   }

   public void onEnable(JSObject var1) {
      int var9 = 405424053;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1051574872) {
         var9 = 635812334;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m223(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 791531377) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1051574872) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1622304127 ^ var9)) {
            int var10000 = 191663269 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 791531377 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (325889700 ^ var9)) {
               var10000 = 2043311392 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1094803174 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1023483379 ^ var9)) {
                  var10000 = 649209070 ^ var9;
                  throw new IOException();
               }
            }
         }
      }
   }

   public void onDisable(JSObject var1) {
      int var9 = 846307522;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1819474415) {
         var9 = 1231508194;
         HashMap var5 = this.f297;
         String var3 = ajbmjzpxmc(m224(), var9);
         var5.put(var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1262130962) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1262130962) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 214588033
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1084901984
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 193319813
            );

            throw new IllegalAccessException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1819474415) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1952185939);

         throw new RuntimeException("double");
      }
   }

   public ArrayList<C41> getSettings() {
      int var5 = 1634450771;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 190704283) {
         return this.f292;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1002581224) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1063167878
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 190704283
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1866135533
         );

         throw new IOException();
      }
   }

   public String getName() {
      int var5 = 415535749;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -970681304) {
         return this.f293;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1801908223) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1060173159
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -970681304
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 683413015
         );

         throw new IOException();
      }
   }

   public String getAuthor() {
      int var5 = 1209056026;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1082513618) {
         return this.f294;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1082513618) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1138469453
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 830995154
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 848969362
         );

         throw new RuntimeException();
      }
   }

   public String getDescription() {
      int var5 = 1620200123;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 76699099) {
         return this.f295;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 76699099) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 860256377
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1348915739
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 675724518
         );

         throw new IllegalAccessException();
      }
   }

   public File getFile() {
      int var5 = 715535143;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1429313849) {
         return this.f296;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1429313849) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 22894927
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1943539503
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2128978871
         );

         throw new IllegalAccessException();
      }
   }

   public HashMap<String, JSObject> getEventHashMap() {
      int var5 = 256850420;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 2054803360) {
         return this.f297;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2054803360) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 7856903
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1955630189
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1599321730
         );

         throw new IllegalAccessException();
      }
   }

   public C160 getScriptModule() {
      int var5 = 1314082613;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1922726314) {
         return this.f298;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1654835630) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1312433380
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1922726314
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1681311600
         );

         throw new RuntimeException();
      }
   }

   public boolean isInitializedSettings() {
      int var5 = 2098241592;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -393936445) {
         return this.f299;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1890147696) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2050010510
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -393936445
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1299098872
         );

         throw new IOException();
      }
   }

   public boolean isReloadable() {
      int var5 = 1599932025;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -85445686) {
         return this.f300;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -939691781) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1937129853
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -85445686
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2145135549
         );

         throw new IOException();
      }
   }

   public void setReloadable(boolean var1) {
      int var6 = 826749089;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1975941879) {
         this.f300 = var1;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1873887136) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1474198207
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1975941879
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2129171707
         );

         throw new IOException();
      }
   }

   static {
      f304[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f304[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f304[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f304[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f304[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f304[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f304[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f304[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f304[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f304[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f304[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f304[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f304[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f304[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f304[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(3555300627787746116L).nextInt();
      f301 = -772075224 ^ var3;
   }

   public static String ajbmjzpxmc(byte[] var0, int var1) {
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
         byte[] var28 = f303;
         int var35 = f303.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m207() {
      return new byte[]{
         84,
         64,
         22,
         112,
         1,
         48,
         51,
         22,
         73,
         92,
         84,
         25,
         15,
         61,
         35,
         111,
         82,
         37,
         40,
         78,
         104,
         121,
         2,
         102,
         8,
         11,
         41,
         16,
         105,
         40,
         8,
         50,
         48,
         113,
         126,
         41,
         56,
         78,
         107,
         43,
         89,
         65,
         127,
         101,
         79,
         77,
         34,
         75,
         66,
         15,
         50,
         30,
         7,
         19,
         101,
         105,
         82,
         117,
         38,
         112,
         99,
         81,
         114,
         59,
         77,
         20,
         31,
         45,
         85,
         84,
         71,
         12,
         61,
         66,
         104,
         91,
         20,
         8,
         66,
         89,
         45,
         98,
         98,
         52,
         89,
         75,
         75,
         91,
         59,
         23,
         38,
         91,
         126,
         21,
         12,
         17,
         19
      };
   }

   private static byte[] m208() {
      return new byte[]{-104, -113, 46, 32, 48, 117, 1, 83, 126, 9, 102, 74, 55, 103};
   }

   private static byte[] m209() {
      return new byte[]{-101, -116, 37, 53, 55, 101, 4, 79, 112, 0, 101, 79, 60, 120, 21, 18, 101, 125, 17, 18, 89, 47, 49, 61};
   }

   private static byte[] m210() {
      return new byte[]{-101, -114, 36, 48, 57, 101, 3, 75, 127, 12, 101, 77, 61, 125};
   }

   private static byte[] m211() {
      return new byte[]{-101, -119, 47, 48, 49, 99, 7, 75, 126, 9, 101, 74, 54, 125, 19, 106, 102, 82};
   }

   private static byte[] m212() {
      return new byte[]{-101, -121, 36, 37, 53, 107, 5, 87, 112, 13, 101, 78, 61, 107};
   }

   private static byte[] m213() {
      return new byte[]{-101, -119, 46, 50, 49, 111, 1, 70, 123, 15};
   }

   private static byte[] m214() {
      return new byte[]{-101, -120, 37, 46, 57, 102, 6, 83, 121, 0};
   }

   private static byte[] m215() {
      return new byte[]{-101, -113, 47, 56, 50, 98, 4, 76, 113, 15, 101, 76, 54, 113, 16, 15, 101, 121, 16, 24, 89, 45};
   }

   private static byte[] m216() {
      return new byte[]{-98, -120, 39, 56, 50, 103, 3, 68, 120, 3, 99, 77, 55, 122, 21, 13, 99, 113, 28, 26, 89, 36, 49, 57, 56, 76, 24, 65};
   }

   private static byte[] m217() {
      return new byte[]{-101, -114, 35, 54, 49, 97, 5, 79, 126, 1, 101, 77, 58, 122};
   }

   private static byte[] m218() {
      return new byte[]{-101, -114, 36, 36, 57, 105, 6, 64, 120, 30};
   }

   private static byte[] m219() {
      return new byte[]{-104, -119, 37, 54, 54, 100, 6, 79, 123, 19, 103, 74, 56, 119, 22, 26, 96, 118, 27, 11, 95, 50, 55, 63, 58, 90, 26, 67};
   }

   private static byte[] m220() {
      return new byte[]{-101, -117, 39, 50, 51, 107, 7, 81, 122, 7, 101, 73, 62, 68, 17, 52, 102, 113, 27, 29};
   }

   private static byte[] m221() {
      return new byte[]{-101, -115, 36, 49, 56, 98, 4, 66, 113, 9, 101, 92, 61, 110, 26, 48, 101, 124};
   }

   private static byte[] m222() {
      return new byte[]{
         -101,
         -115,
         47,
         35,
         56,
         125,
         11,
         87,
         127,
         30,
         101,
         68,
         54,
         96,
         26,
         21,
         106,
         123,
         30,
         23,
         89,
         40,
         59,
         61,
         49,
         97,
         17,
         71,
         95,
         112,
         57,
         100,
         9,
         36,
         71,
         99
      };
   }

   private static byte[] m223() {
      return new byte[]{-100, -116, 35, 45, 48, 108, 0, 68, 125, 8, 103, 64, 55, 105};
   }

   private static byte[] m224() {
      return new byte[]{-101, -115, 37, 37, 52, 105, 11, 84, 112, 9, 101, 73, 60, 96, 22, 58};
   }

   private static int m225(int var0, int var1) {
      return var0 ^ var1;
   }

   private static class ColorConstructor implements Function<JSObject, Color> {
      private static int f1996;
      private transient int f1997;
      private static String[] f1998 = new String[17];

      private ColorConstructor() {
         int var4 = 1910748723;
         this.f1997 = 1572914016 ^ f1996;

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
               case 212418785:
               case 296564196:
                  return;
               case 415755166:
                  break;
               case 932656990:
               default:
                  throw new IOException();
            }
         }
      }

      public Color apply(JSObject var1) {
         int var46 = 1899755753;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1981823157) {
            var46 = 579706915;
            String var3 = srbbesvwym(m2029(), m2026(), var46);
            if (var1.hasMember(var3)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 342688025) {
                  var46 = 41834491;
                  String var5 = srbbesvwym(m2031(), m2026(), var46);
                  int var41 = (Integer)var1.getMember(var5);
                  return new Color(var41);
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 342688025) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 884001056);

                  throw new IOException("double");
               }
            } else {
               var46 = 768203833;
               String var34 = srbbesvwym(m2027(), m2026(), var46);
               int var8 = (Integer)var1.getMember(var34);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1850663369) {
                  var46 = 1668569301;
                  String var35 = srbbesvwym(m2033(), m2026(), var46);
                  int var9 = (Integer)var1.getMember(var35);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 463652523) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 463652523) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 996505297);

                     throw new RuntimeException("double");
                  }

                  var46 = 237686526;
                  String var36 = srbbesvwym(m2028(), m2026(), var46);
                  int var10 = (Integer)var1.getMember(var36);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1901492208) {
                     var46 = 915090029;
                     int var11 = 255;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1269214359) {
                        var46 = 81261020;
                        String var37 = srbbesvwym(m2030(), m2026(), var46);
                        if (var1.hasMember(var37)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 650088160) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 650088160) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 433613171);

                              throw new RuntimeException("double");
                           }

                           var46 = 446955507;
                           String var38 = srbbesvwym(m2032(), m2026(), var46);
                           var11 = (Integer)var1.getMember(var38);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -719323240) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -719323240) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1981566738);

                              throw new RuntimeException("double");
                           }
                        }

                        return new Color(var8, var9, var10, var11);
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1269214359) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1425232673);

                     throw new RuntimeException("double");
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 334675928) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (583127852 ^ var46)) {
                     int var10000 = 968828434 ^ var46;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1901492208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (2069556529 ^ var46)) {
                        var10000 = 2022437833 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1850663369 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (2061164858 ^ var46)) {
                           var10000 = 254313988 ^ var46;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1981823157) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 673479732);

            throw new IllegalAccessException("double");
         }
      }

      static {
         f1998[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
         f1998[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
         f1998[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
         f1998[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
         f1998[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
         f1998[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
         f1998[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
         f1998[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
         f1998[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
         f1998[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
         f1998[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
         f1998[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
         f1998[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
         f1998[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
         f1998[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
         f1998[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
         f1998[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
         int var3 = new Random(-4149340463037838226L).nextInt();
         f1996 = -1372733937 ^ var3;
      }

      public static String srbbesvwym(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m2026() {
         return new byte[]{
            29,
            97,
            39,
            50,
            13,
            71,
            112,
            51,
            44,
            78,
            57,
            70,
            63,
            98,
            68,
            107,
            93,
            38,
            19,
            64,
            65,
            96,
            77,
            118,
            79,
            64,
            10,
            29,
            77,
            40,
            60,
            127,
            114,
            21,
            109,
            40,
            1,
            28,
            71,
            27,
            35,
            33,
            76,
            13,
            29,
            105,
            26,
            14,
            51,
            7,
            83,
            73,
            52,
            90,
            116,
            89,
            127,
            39,
            45
         };
      }

      private static byte[] m2027() {
         return new byte[]{-44, -88, 31, 114, 61, 17, 72, 100};
      }

      private static byte[] m2028() {
         return new byte[]{-47, -83, 16, 102, 53, 29, 69, 116, 26, 25};
      }

      private static byte[] m2029() {
         return new byte[]{-42, -87, 30, 109, 61, 20, 73, 122};
      }

      private static byte[] m2030() {
         return new byte[]{-37, -81, 21, 101, 60, 27, 66, 115, 20, 23, 11, 17};
      }

      private static byte[] m2031() {
         return new byte[]{-41, -81, 31, 105, 57, 22, 73, 122};
      }

      private static byte[] m2032() {
         return new byte[]{-41, -86, 17, 106, 56, 30, 69, 115, 27, 18, 13, 17};
      }

      private static byte[] m2033() {
         return new byte[]{-46, -88, 17, 109, 56, 3, 73, 101, 28, 26, 8, 30};
      }
   }

   private class CreateDrag implements Function<JSObject, C336> {
      private static int f268;
      private transient int f269;
      private static String f270 = ByteBuffer.wrap(m181()).asCharBuffer().toString();
      private static String[] f271 = new String[19];

      private CreateDrag() {
         int var7 = 620070573;
         super();
         m182(var7, 1341443703);
         var7 = 1795246298;
         this.f269 = 1939463251 ^ f268;
         m182(var7, 891997368);
      }

      public C336 apply(JSObject var1) {
         int var41;
         label71: {
            var41 = 1543137145;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -539804726) {
               var41 = 1725279248;
               String var3 = hocvmgelwe(m178(), var41);
               int var6 = (Integer)var1.getMember(var3);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 917332099) {
                  var41 = 1005348841;
                  String var23 = hocvmgelwe(m179(), var41);
                  int var7 = (Integer)var1.getMember(var23);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -547143863) {
                     var41 = 1919429981;
                     if (C387.mc.currentScreen instanceof GuiChat) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1824429333) {
                           break label71;
                        }

                        var41 = 219940802;
                        Minecraft var19 = C387.mc;
                        var19.displayGuiScreen(null);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1759526416) {
                           break label71;
                        }

                        var41 = 1567544341;
                     } else {
                        var41 = m182(var41, 788986184);
                     }

                     C359 var20 = C359.INSTANCE;
                     C160 var27 = C55.access$300(C55.this);
                     StringBuilder var4 = new StringBuilder();
                     String var31 = hocvmgelwe(m180(), var41);
                     StringBuilder var28 = var4.append(var31);
                     String var34 = C55.access$400(C55.this);
                     String var30 = var28.append(var34).toString();
                     float var36 = var6;
                     float var37 = var7;
                     C336 var8 = var20.createDrag(var27, var30, var36, var37);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -344547158) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -344547158) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != (1368782717 ^ var41));

                        int var49 = 1029688794 ^ var41;
                        throw new RuntimeException("double");
                     }

                     var41 = 1667064595 ^ var41;
                     C321.loadDragData();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -241321935) {
                        int var48 = 1317623302 ^ var41;
                        return var8;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -241321935) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (374948682 ^ var41)) {
                  int var44 = 223363028 ^ var41;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -539804726 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1772485377 ^ var41)) {
                     var44 = 538564710 ^ var41;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -547143863 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1868502861 ^ var41)) {
                        var44 = 455407398 ^ var41;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 917332099 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (924287860 ^ var41)) {
                           var44 = 231190202 ^ var41;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1759526416) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1150004941 ^ var41)) {
               int var10000 = 1691489622 ^ var41;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1824429333 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1812982819 ^ var41)) {
                  var10000 = 1756163639 ^ var41;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      static {
         f271[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
         f271[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
         f271[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
         f271[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
         f271[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
         f271[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
         f271[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
         f271[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
         f271[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
         f271[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
         f271[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f271[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f271[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
         f271[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
         f271[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
         f271[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
         f271[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
         f271[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
         f271[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         int var3 = new Random(-21149587124145206L).nextInt();
         f268 = 419019293 ^ var3;
      }

      public static String hocvmgelwe(byte[] var0, int var1) {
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
         String var29 = f270;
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

      private static byte[] m178() {
         return new byte[]{0, 0, 0, 8, 0, 0, 0, 0};
      }

      private static byte[] m179() {
         return new byte[]{0, 0, 0, 8, 0, 0, 0, 8};
      }

      private static byte[] m180() {
         return new byte[]{0, 0, 0, 6, 0, 0, 0, 16};
      }

      private static byte[] m181() {
         return new byte[]{
            49,
            94,
            50,
            91,
            50,
            94,
            57,
            70,
            52,
            81,
            49,
            86,
            50,
            89,
            50,
            111,
            49,
            89,
            48,
            91,
            51,
            93,
            56,
            76,
            52,
            88,
            49,
            81,
            48,
            89,
            51,
            109,
            49,
            70,
            54,
            84,
            53,
            70,
            52,
            90,
            52,
            65,
            49,
            65
         };
      }

      private static int m182(int var0, int var1) {
         return var1 ^ var0;
      }
   }

   private class InitializeScript implements Function<JSObject, C55> {
      private static int f1167;
      private transient int f1168;
      private static String[] f1169 = new String[15];

      private InitializeScript() {
         int var7 = 1361906764;
         super();
         m1018(var7, 1371909743);
         var7 = 15245859;
         this.f1168 = 2120716100 ^ f1167;

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
               case 14293224:
               case 1927622567:
                  return;
               case 1162835452:
                  break;
               case 1795534036:
               default:
                  throw new IllegalAccessException();
            }
         }
      }

      public C55 apply(JSObject var1) {
         int var27 = 444496581;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -738994648) {
            var27 = 604790387;
            C55 var5 = C55.this;
            String var4 = rbnwgpmsjq(m1016(), m1014(), var27);
            String var16 = (String)var1.getMember(var4);
            C55.access$502(var5, var16);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 543355801) {
               var27 = 1546025416;
               C55 var8 = C55.this;
               String var23 = rbnwgpmsjq(m1015(), m1014(), var27);
               String var19 = (String)var1.getMember(var23);
               C55.access$402(var8, var19);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -516698558) {
                  var27 = 104499320;
                  C55 var11 = C55.this;
                  String var24 = rbnwgpmsjq(m1017(), m1014(), var27);
                  String var22 = (String)var1.getMember(var24);
                  C55.access$602(var11, var22);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 835994560) {
                     return C55.this;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 835994560) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1940343697);

                     throw new IOException("double");
                  }
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -516698558) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 847563134
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1139932041
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 141301712
                  );

                  throw new IOException();
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 543355801) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 336529578);

               throw new IOException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -738994648) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 2000418154);

            throw new IllegalAccessException("double");
         }
      }

      static {
         f1169[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
         f1169[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
         f1169[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
         f1169[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
         f1169[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
         f1169[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
         f1169[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
         f1169[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
         f1169[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
         f1169[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
         f1169[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
         f1169[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
         f1169[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
         f1169[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
         f1169[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
         int var3 = new Random(-6165911539105130129L).nextInt();
         f1167 = 168341361 ^ var3;
      }

      public static String rbnwgpmsjq(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m1014() {
         return new byte[]{
            90,
            37,
            44,
            122,
            79,
            123,
            72,
            105,
            111,
            49,
            17,
            68,
            97,
            124,
            40,
            56,
            77,
            127,
            97,
            40,
            6,
            55,
            96,
            62,
            19,
            21,
            7,
            86,
            62,
            41,
            36,
            15,
            33,
            7,
            81,
            15,
            17,
            39,
            39,
            20,
            87,
            92,
            28,
            124,
            114,
            75,
            87,
            44,
            125,
            97,
            110,
            110,
            124,
            6,
            125,
            70,
            85,
            58,
            114,
            10,
            23,
            108,
            24,
            36,
            103,
            48,
            25,
            64,
            67,
            87,
            50,
            51,
            16,
            13,
            84,
            76,
            47,
            58,
            103,
            10,
            97,
            110,
            102,
            10,
            93,
            27,
            105,
            29,
            70,
            76,
            25,
            18,
            59,
            23,
            127,
            6,
            54,
            81,
            78,
            65,
            10,
            2,
            53,
            95,
            34,
            9
         };
      }

      private static byte[] m1015() {
         return new byte[]{-107, -17, 24, 40, 127, 44, 125, 46, 94, 100, 32, 3, 85, 35, 24, 122, 120, 63, 80, 119, 55, 109, 84, 102};
      }

      private static byte[] m1016() {
         return new byte[]{-110, -22, 24, 35, 118, 42, 123, 60, 88, 98};
      }

      private static byte[] m1017() {
         return new byte[]{-107, -22, 24, 47, 118, 55, 123, 47, 95, 104, 33, 31, 85, 55};
      }

      private static int m1018(int var0, int var1) {
         return var1 ^ var0;
      }
   }
}
