package a.core.util;

import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.configuration.ConfigurationProvider;
import com.viaversion.viaversion.api.configuration.ViaVersionConfig;
import com.viaversion.viaversion.api.platform.PlatformTask;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent;
import com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import io.netty.channel.EventLoop;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.ScheduledFuture;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.logging.Logger;
import org.apache.logging.log4j.LogManager;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C64 implements ViaPlatform<UUID> {
   private final Logger f335;
   private final C476 f336;
   private final File f337;
   private final ViaAPI<UUID> f338;
   private static int f339;
   private transient int f340;
   private static String[] f341 = new String[17];

   public C64(File var1) {
      int var25 = 951322982;
      super();
      m242(var25, 2030300562);
      var25 = 1102570740;
      this.f340 = 2084010230 ^ f339;
      var25 = m242(var25, 2002770087);
      var25 = 1099323305 ^ var25;
      org.apache.logging.log4j.Logger var19 = LogManager.getLogger("ViaVersion");
      C206 var3 = new C206(var19);
      this.f335 = var3;
      var25 = 570139123 ^ var25;
      Path var9 = var1.toPath();
      Path var6 = var9.resolve("ViaVersion");
      var25 = 1574004872 ^ var25;
      File var22 = var6.resolve("viaversion.yml").toFile();
      C476 var15 = new C476(var22);
      this.f336 = var15;
      var25 = 366680988 ^ var25;
      File var17 = var6.toFile();
      this.f337 = var17;
      var25 = 6262358 ^ var25;
      C364 var18 = new C364();
      this.f338 = var18;
      int var10000 = 774575110 ^ var25;
   }

   public static String legacyToJson(String var0) {
      int var9 = 1082302792;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 68487746) {
         GsonComponentSerializer var1 = GsonComponentSerializer.gson();
         LegacyComponentSerializer var2 = LegacyComponentSerializer.legacySection();
         TextComponent var6 = var2.deserialize(var0);
         return (String)var1.serialize(var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1959921992) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2111833469
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 68487746
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2130400620
         );

         throw new IOException();
      }
   }

   public Logger getLogger() {
      int var5 = 1719035133;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 867379179) {
         return this.f335;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -459969709) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1388117000
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 867379179
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1936720455
         );

         throw new RuntimeException();
      }
   }

   public String getPlatformName() {
      int var4 = 1885937547;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -2092368805) {
         var4 = 201784708;
         return hmwdpvujcs(m239(), m238(), var4);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1614277664) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 301934646
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -2092368805
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 2118705985
         );

         throw new IllegalAccessException();
      }
   }

   public String getPlatformVersion() {
      int var5 = 1878011793;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 2139192459) {
         return String.valueOf(47);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1950210464) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 186919464
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2139192459
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 207071166
         );

         throw new IOException();
      }
   }

   public String getPluginVersion() {
      int var4 = 366146077;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1365798680) {
         var4 = 2089620236;
         return hmwdpvujcs(m240(), m238(), var4);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1365798680) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 337896911
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -462907293
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1664633776
         );

         throw new RuntimeException();
      }
   }

   public C167 runAsync(Runnable var1) {
      int var11 = 73905471;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 591243768) {
         ExecutorService var7 = C28.getInstance().getAsyncExecutor();
         CompletableFuture var5 = CompletableFuture.runAsync(var1, var7);
         Function var8 = var0 -> {
            int var7x = 669470722;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == 1060798481) {
               var7x = 258997569;
               if (!(var0 instanceof CancellationException)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == 2071980552) {
                     var7x = 363273520;
                     var0.printStackTrace();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != -1388779136) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != -1388779136) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1422625745);

                        throw new RuntimeException("double");
                     }

                     return null;
                  }
               } else {
                  label49:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7x)) {
                        case 199308598:
                           break;
                        case 233371074:
                        case 1233190966:
                           return null;
                        case 2050811573:
                        default:
                           break label49;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != -1065014325) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == (934151046 ^ var7x)) {
                  int var10000 = 1069843542 ^ var7x;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == 1060798481 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == (1825072907 ^ var7x)) {
                     var10000 = 1129581858 ^ var7x;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == 2071980552 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == (346894977 ^ var7x)) {
                        var10000 = 637129617 ^ var7x;
                        throw new IOException();
                     }
                  }
               }
            }
         };
         CompletableFuture var6 = var5.exceptionally(var8);
         return new C167(var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -49370094) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 139178534
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 591243768
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1776739151
         );

         throw new IOException();
      }
   }

   public C167 runSync(Runnable var1) {
      int var12 = 1150867300;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 617003810) {
         EventLoop var5 = C28.getInstance().getEventLoop();
         Future var6 = var5.submit(var1);
         GenericFutureListener var9 = this.m232();
         Future var7 = var6.addListener(var9);
         return new C167(var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 874821003) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 220832301
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 617003810
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 314138473
         );

         throw new IllegalAccessException();
      }
   }

   public PlatformTask runSync(Runnable var1, long var2) {
      int var23 = 515053733;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -174537432) {
         EventLoop var10 = C28.getInstance().getEventLoop();
         Callable var13 = () -> {
            int var7 = 339721287;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1577197000) {
               return this.runSync(var1);
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 808699699) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1860616012
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1577197000
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1014901697
               );

               throw new IllegalAccessException();
            }
         };
         long var18 = var2 * 50L;
         TimeUnit var20 = TimeUnit.MILLISECONDS;
         ScheduledFuture var11 = var10.schedule(var13, var18, var20);
         GenericFutureListener var15 = this.m232();
         Future var12 = var11.addListener(var15);
         return new C167(var12);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -174537432) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 837387887
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1150185994
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 2049810106
         );

         throw new RuntimeException();
      }
   }

   public PlatformTask runRepeatingSync(Runnable var1, long var2) {
      int var25 = 2044473704;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -824079549) {
         EventLoop var12 = C28.getInstance().getEventLoop();
         Runnable var15 = () -> {
            int var7 = 1909788746;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1901559213) {
               this.runSync(var1);
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1901559213) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1269751912
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -378319688
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 215023134
               );

               throw new RuntimeException();
            }
         };
         long var20 = var2 * 50L;
         TimeUnit var22 = TimeUnit.MILLISECONDS;
         ScheduledFuture var13 = var12.scheduleAtFixedRate(var15, 0L, var20, var22);
         GenericFutureListener var17 = this.m232();
         Future var14 = var13.addListener(var17);
         return new C167(var14);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 687962570) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 688848945
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -824079549
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 804739944
         );

         throw new IOException();
      }
   }

   private <T extends Future<?>> GenericFutureListener<T> m232() {
      int var4 = 1983348035;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1313084901) {
         return var0 -> {
            int var9 = 553673279;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 134418937) {
               var9 = 293767518;
               if (var0.isCancelled()) {
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1944827152) {
                  var9 = 1126285250;
                  if (var0.cause() != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 420347410) {
                        var9 = 390864383;
                        var0.cause().printStackTrace();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1168052232) {
                           return;
                        }
                     }
                  } else {
                     label55:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                           case 34676902:
                           case 1851987612:
                              return;
                           case 763393541:
                           default:
                              break label55;
                           case 1985042590:
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 420347410) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1276367066 ^ var9)) {
                  int var10000 = 465885548 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1168052232 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (398550214 ^ var9)) {
                     var10000 = 786337209 ^ var9;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1944827152 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (143731461 ^ var9)) {
                        var10000 = 1524326869 ^ var9;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 134418937 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (951157865 ^ var9)) {
                           var10000 = 1875814985 ^ var9;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -2140710022 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1675821269 ^ var9)) {
                              var10000 = 1220835618 ^ var9;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         };
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -554760136) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1867833852
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1313084901
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1829310127
         );

         throw new RuntimeException();
      }
   }

   public ViaCommandSender[] getOnlinePlayers() {
      int var5 = 379717450;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1257227696) {
         return new ViaCommandSender[1337];
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1257227696) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 612011565
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1237472394
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1354065834
         );

         throw new IllegalAccessException();
      }
   }

   private ViaCommandSender[] m233() {
      int var5 = 27542721;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 220341768) {
         return new ViaCommandSender[1337];
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 220341768) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 580766398
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1500636698
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 258535131
         );

         throw new IOException();
      }
   }

   public void sendMessage(UUID var1, String var2) {
      int var5 = 1076932195;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 25522970) {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 25522970) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1263485650
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1489227904
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 498563300
         );

         throw new IllegalAccessException();
      }
   }

   public boolean kickPlayer(UUID var1, String var2) {
      int var6 = 483490757;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -427041240) {
         return false;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -427041240) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1504259878
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1908530317
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 560491741
         );

         throw new IllegalAccessException();
      }
   }

   public boolean isPluginEnabled() {
      int var4 = 1223066739;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1194599322) {
         return true;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -821282935) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 360361767
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1194599322
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1281657566
         );

         throw new RuntimeException();
      }
   }

   public ViaAPI<UUID> getApi() {
      int var5 = 360351541;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1412154968) {
         return this.f338;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1412154968) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 545434838
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 998147482
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 384084868
         );

         throw new RuntimeException();
      }
   }

   public ViaVersionConfig getConf() {
      int var5 = 1460432283;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1201443622) {
         return this.f336;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1611340856) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2053327579
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1201443622
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1060921121
         );

         throw new IOException();
      }
   }

   public ConfigurationProvider getConfigurationProvider() {
      int var5 = 1682745059;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 577058587) {
         return this.f336;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 577058587) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1587914076
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1832396392
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1572513312
         );

         throw new RuntimeException();
      }
   }

   public File getDataFolder() {
      int var5 = 57606376;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 460851008) {
         return this.f337;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 460851008) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1760688142
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 330929035
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1485910926
         );

         throw new IOException();
      }
   }

   public void onReload() {
      int var6 = 1514522644;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -768720734) {
         var6 = 1768963489;
         Logger var3 = this.f335;
         String var2 = hmwdpvujcs(m241(), m238(), var6);
         var3.info(var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1266806027) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -8424255) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1930512655 ^ var6)) {
            int var10000 = 1615444312 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1266806027 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (73275618 ^ var6)) {
               var10000 = 1354301623 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -768720734 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (54865331 ^ var6)) {
                  var10000 = 1801322479 ^ var6;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public JsonObject getDump() {
      int var4 = 2121614759;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -206951109) {
         return new JsonObject();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 38016880) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 31981842
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -206951109
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1908917455
         );

         throw new IOException();
      }
   }

   public boolean isOldClientsAllowed() {
      int var4 = 732351775;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1563846905) {
         return true;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1536494273) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1195757627
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1563846905
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1689311562
         );

         throw new IllegalAccessException();
      }
   }

   public boolean hasPlugin(String var1) {
      int var5 = 106934083;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 855472664) {
         return false;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 847331394) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 602606950
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 855472664
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 18226255
         );

         throw new IOException();
      }
   }

   static {
      f341[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f341[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f341[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f341[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f341[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f341[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f341[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f341[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f341[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f341[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f341[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f341[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f341[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f341[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f341[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f341[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f341[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(6753691091752817975L).nextInt();
      f339 = -103233751 ^ var3;
   }

   public static String hmwdpvujcs(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m238() {
      return new byte[]{
         82,
         122,
         118,
         13,
         98,
         80,
         111,
         19,
         10,
         72,
         38,
         117,
         76,
         55,
         34,
         73,
         94,
         18,
         73,
         67,
         105,
         78,
         83,
         71,
         69,
         30,
         102,
         60,
         100,
         58,
         120,
         67,
         53,
         52,
         66,
         29,
         41,
         97,
         126,
         83,
         83,
         35,
         44,
         126,
         47,
         13,
         8,
         102,
         97,
         40,
         101,
         73,
         106,
         122,
         37,
         51,
         84,
         33,
         101,
         25,
         70,
         12,
         69,
         16,
         3,
         111,
         40,
         113,
         89,
         64,
         25,
         84,
         26,
         106,
         79,
         84,
         66,
         53,
         5,
         84,
         7,
         85,
         103,
         109,
         28,
         67,
         23,
         58,
         63,
         66,
         87,
         120,
         32,
         120,
         58,
         39,
         43,
         60,
         57,
         87,
         4,
         50,
         87,
         79,
         74,
         82,
         65,
         79,
         20,
         106,
         76,
         16,
         28,
         98,
         121,
         24,
         98,
         48,
         10,
         52,
         15,
         75
      };
   }

   private static byte[] m239() {
      return new byte[]{-98, -75, 71, 108, 90, 13, 88, 66, 50, 55, 22, 7, 123, 95};
   }

   private static byte[] m240() {
      return new byte[]{-98, -75, 78, 0, 84, 76, 95, 21, 57, 80, 20, 119};
   }

   private static byte[] m241() {
      return new byte[]{
         -99,
         -78,
         64,
         99,
         91,
         15,
         92,
         70,
         50,
         39,
         23,
         39,
         122,
         125,
         27,
         12,
         109,
         79,
         113,
         21,
         88,
         23,
         101,
         95,
         124,
         95,
         85,
         105,
         92,
         112,
         73,
         84,
         3,
         126,
         123,
         78,
         26,
         57,
         70,
         5,
         98,
         117,
         26,
         34,
         22,
         94,
         59,
         54,
         89,
         46,
         84,
         94,
         92,
         106,
         28,
         77,
         103,
         122,
         93,
         87,
         119,
         27,
         115,
         76,
         58,
         48,
         27,
         33,
         97,
         89,
         40,
         23,
         44,
         58,
         118,
         3,
         113,
         117,
         61,
         77,
         54,
         10,
         81,
         52,
         37,
         5,
         36,
         126,
         7,
         30,
         102,
         33,
         22,
         105
      };
   }

   private static int m242(int var0, int var1) {
      return var1 ^ var0;
   }
}
