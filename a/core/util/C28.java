package a.core.util;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.viaversion.viaversion.ViaManagerImpl;
import com.viaversion.viaversion.ViaManagerImpl.ViaManagerBuilder;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import io.netty.channel.EventLoop;
import io.netty.channel.local.LocalEventLoopGroup;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.logging.Logger;
import org.apache.logging.log4j.LogManager;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C28 {
   public static final int PROTOCOL_VERSION = 47;
   private static final C28 f118;
   private final Logger f119;
   private final CompletableFuture<Void> f120;
   private ExecutorService f121;
   private EventLoop f122;
   private File f123;
   private int f124;
   private String f125;
   public C142 asyncSlider;
   private static int f126;
   private transient int f127;
   private static String[] f128 = new String[17];

   public C28() {
      int var10 = 758403186;
      super();
      m128(var10, 1458541086);
      var10 = 2077999724;
      this.f127 = 938253473 ^ f126;
      var10 = m128(var10, 1381752473);
      var10 = 1878897739 ^ var10;
      org.apache.logging.log4j.Logger var7 = LogManager.getLogger("ViaMCP");
      C206 var2 = new C206(var7);
      this.f119 = var2;
      int var10000 = 147133165 ^ var10;
      CompletableFuture var6 = new CompletableFuture();
      this.f120 = var6;
   }

   public static C28 getInstance() {
      return f118;
   }

   public void start() {
      int var59 = 1505076060;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -844293406) {
         var59 = 328641149;
         ThreadFactoryBuilder var1 = new ThreadFactoryBuilder();
         boolean var33 = true;
         ThreadFactoryBuilder var6 = var1.setDaemon(var33);
         String var34 = rkukuwpopd(m125(), m124(), var59);
         ThreadFactory var5 = var6.setNameFormat(var34).build();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1665838104) {
            label160: {
               var59 = 568612131;
               byte var35 = 8;
               ExecutorService var36 = Executors.newFixedThreadPool(var35, var5);
               this.f121 = var36;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 253929753) {
                  var59 = 1457594455;
                  byte var3 = 1;
                  LocalEventLoopGroup var37 = new LocalEventLoopGroup(var3, var5);
                  EventLoop var38 = var37.next();
                  this.f122 = var38;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1224146246) {
                     var59 = 231661374;
                     EventLoop var12 = this.f122;
                     CompletableFuture var40 = this.f120;
                     Callable var41 = var40::join;
                     var12.submit(var41);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1853290992) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1853290992) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1513967755);

                        throw new IllegalAccessException("double");
                     }

                     var59 = 242689886;
                     byte var42 = 47;
                     this.setVersion(var42);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1941519088) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1941519088) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1030574766);

                        throw new IllegalAccessException("double");
                     }

                     var59 = 1490960850;
                     String var54 = rkukuwpopd(m127(), m124(), var59);
                     File var43 = new File(var54);
                     this.f123 = var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -957215086) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -957215086) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 877274904);

                        throw new IllegalAccessException("double");
                     }

                     var59 = 1968433225;
                     if (this.f123.mkdir()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1432403381) {
                           break label160;
                        }

                        var59 = 2036941059;
                        Logger var20 = this.getjLogger();
                        String var44 = rkukuwpopd(m126(), m124(), var59);
                        var20.info(var44);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -884340709) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -884340709) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 39939904);

                           throw new IllegalAccessException("double");
                        }

                        var59 = 1078470938;
                     } else {
                        var59 = 1078470938;
                     }

                     ViaManagerBuilder var21 = ViaManagerImpl.builder();
                     C154 var45 = new C154();
                     ViaManagerBuilder var22 = var21.injector(var45);
                     C7 var46 = new C7();
                     ViaManagerBuilder var23 = var22.loader(var46);
                     File var56 = this.f123;
                     C64 var47 = new C64(var56);
                     Via.init(var23.platform(var47).build());
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 37832914) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 37832914) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != (1906733681 ^ var59));

                        int var79 = 84437338 ^ var59;
                        throw new RuntimeException("double");
                     }

                     var59 = 1505198743 ^ var59;
                     MappingDataLoader.enableMappingsCache();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -805479320) {
                        break label160;
                     }

                     var59 = 263173877 ^ var59;
                     ((ViaManagerImpl)Via.getManager()).init();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1300173888) {
                        var59 = 1628857675 ^ var59;
                        File var51 = this.f123;
                        C427 var28 = new C427(var51);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1171013221) {
                           var59 = 1231329662 ^ var59;
                           File var53 = this.f123;
                           C70 var29 = new C70(var53);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -250148247) {
                              var59 = 868162389 ^ var59;
                              CompletableFuture var31 = this.f120;
                              var31.complete(null);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1827655872) {
                                 int var76 = 317570272 ^ var59;
                                 return;
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1827655872) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != (1866270998 ^ var59));

                              int var75 = 1301599442 ^ var59;
                              throw new IOException("double");
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -250148247) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != (284127487 ^ var59));

                           int var74 = 238656368 ^ var59;
                           throw new IllegalAccessException("double");
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1171013221) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != (301643233 ^ var59));

                        int var73 = 2134992472 ^ var59;
                        throw new IOException("double");
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 253929753) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1601494239 ^ var59)) {
                     int var10000 = 1206595638 ^ var59;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1224146246 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (2085375877 ^ var59)) {
                        var10000 = 775866987 ^ var59;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1300173888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (559478044 ^ var59)) {
                           var10000 = 1963020341 ^ var59;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1432403381) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1249876753 ^ var59)) {
                  int var77 = 1591876235 ^ var59;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -805479320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1250170389 ^ var59)) {
                     var77 = 347610431 ^ var59;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1665838104) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1948658521);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -844293406) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 431729289);

         throw new IllegalAccessException("double");
      }
   }

   public void initAsyncSlider() {
      int var10 = 2106995138;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -323908077) {
         var10 = 971212209;
         byte var3 = -1;
         byte var4 = 5;
         byte var5 = 5;
         byte var6 = 110;
         byte var7 = 20;
         C142 var2 = new C142(var3, var4, var5, var6, var7);
         this.asyncSlider = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -820236919) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -323908077) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (745711480 ^ var10)) {
            int var10000 = 558225709 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -820236919 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1297723239 ^ var10)) {
               var10000 = 1739950082 ^ var10;
               throw new RuntimeException();
            }
         }
      }
   }

   public void initAsyncSlider(int var1, int var2, int var3, int var4) {
      int var16 = 1490334363;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -962226982) {
         var16 = 289100841;
         byte var7 = -1;
         byte var11 = 110;
         int var12 = Math.max(var3, var11);
         C142 var6 = new C142(var7, var1, var2, var12, var4);
         this.asyncSlider = var6;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1982160568) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1982160568) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (177379970 ^ var16)) {
            int var10000 = 1149410781 ^ var16;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1408850535 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1185961979 ^ var16)) {
               var10000 = 2066194024 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -962226982 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1390109577 ^ var16)) {
                  var10000 = 702919294 ^ var16;
                  throw new IOException();
               }
            }
         }
      }
   }

   public Logger getjLogger() {
      int var5 = 1380381094;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1841853134) {
         return this.f119;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1841853134) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 530412119
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 375745785
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 283192078
         );

         throw new RuntimeException();
      }
   }

   public CompletableFuture<Void> getInitFuture() {
      int var5 = 312926473;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1791555512) {
         return this.f120;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1680299752) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1053019204
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1791555512
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1356454825
         );

         throw new RuntimeException();
      }
   }

   public ExecutorService getAsyncExecutor() {
      int var5 = 1249395823;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1405231994) {
         return this.f121;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 900392810) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1462442573
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1405231994
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1604468247
         );

         throw new IllegalAccessException();
      }
   }

   public EventLoop getEventLoop() {
      int var5 = 2057307882;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -721406125) {
         return this.f122;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -721406125) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1967709136
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -814327477
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 175170956
         );

         throw new RuntimeException();
      }
   }

   public File getFile() {
      int var5 = 1193378359;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 957092282) {
         return this.f123;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1568395853) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 713220619
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 957092282
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1921341268
         );

         throw new IOException();
      }
   }

   public String getLastServer() {
      int var5 = 1748339678;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1101815539) {
         return this.f125;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -562652766) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1324451220
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1101815539
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 638013016
         );

         throw new RuntimeException();
      }
   }

   public int getVersion() {
      int var5 = 1982014284;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1323754909) {
         return this.f124;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1323754909) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1117790845
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1987171488
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 185429978
         );

         throw new IllegalAccessException();
      }
   }

   public void setVersion(int var1) {
      int var6 = 510371652;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -211994080) {
         var6 = 1156185046;
         this.f124 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 659545778) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1396972496) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1071524572 ^ var6)) {
            int var10000 = 684885172 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 659545778 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (554945318 ^ var6)) {
               var10000 = 983393383 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -211994080 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1850942924 ^ var6)) {
                  var10000 = 993259238 ^ var6;
                  throw new IOException();
               }
            }
         }
      }
   }

   public void setFile(File var1) {
      int var6 = 1389632025;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1767845686) {
         var6 = 1803760351;
         this.f123 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1545180923) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1767845686) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (264604229 ^ var6)) {
            int var10000 = 1474664060 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1545180923 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (933126943 ^ var6)) {
               var10000 = 1917529939 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 118861577 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1015903799 ^ var6)) {
                  var10000 = 1245341388 ^ var6;
                  throw new IOException();
               }
            }
         }
      }
   }

   public void setLastServer(String var1) {
      int var6 = 183874865;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1470998920) {
         var6 = 1237834502;
         this.f125 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1312741426) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1312741426) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1712009546 ^ var6)) {
            int var10000 = 992192498 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1470998920 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1810533843 ^ var6)) {
               var10000 = 1749092779 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1596413224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (462468181 ^ var6)) {
                  var10000 = 986401500 ^ var6;
                  throw new IOException();
               }
            }
         }
      }
   }

   static {
      f128[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f128[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f128[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f128[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f128[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f128[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f128[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f128[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f128[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f128[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f128[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f128[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f128[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f128[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f128[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f128[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f128[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var6 = 1434530972;
      int var3 = new Random(9144605099082015522L).nextInt();
      f126 = -1330748638 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1408654110) {
         C28 var0 = new C28();
         f118 = var0;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1408654110) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1215059470
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -432163453
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1005766609
         );

         throw new RuntimeException();
      }
   }

   public static String rkukuwpopd(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m124() {
      return new byte[]{
         91,
         96,
         31,
         48,
         71,
         5,
         21,
         35,
         20,
         121,
         25,
         7,
         76,
         5,
         74,
         36,
         11,
         14,
         110,
         66,
         47,
         88,
         70,
         17,
         120,
         64,
         94,
         53,
         9,
         1,
         29,
         34,
         15,
         70,
         6,
         1,
         38,
         8,
         39,
         101,
         14,
         24,
         114,
         125,
         104,
         87,
         116,
         85,
         17,
         29,
         16,
         125,
         31,
         39,
         109,
         16,
         123,
         71,
         89,
         78,
         28,
         98,
         32,
         42,
         97,
         60,
         78,
         87,
         16,
         119,
         44,
         95,
         100,
         122,
         31,
         34,
         34,
         101,
         105,
         99,
         81,
         125,
         61,
         14,
         35,
         62,
         117,
         115,
         91,
         32,
         62,
         106,
         5,
         66,
         64,
         72,
         83,
         74,
         1,
         46,
         127,
         116,
         105,
         124,
         122,
         43,
         17,
         68,
         3,
         93,
         123,
         37,
         24,
         31,
         71,
         56,
         47,
         98,
         53,
         70,
         101
      };
   }

   private static byte[] m125() {
      return new byte[]{-106, -83, 39, 80, 115, 93, 36, 118, 45, 7, 43, 124, 122, 97, 123, 56, 63, 18, 93, 20};
   }

   private static byte[] m126() {
      return new byte[]{
         -105,
         -81,
         44,
         69,
         126,
         67,
         36,
         118,
         33,
         33,
         43,
         67,
         127,
         90,
         115,
         126,
         58,
         89,
         91,
         91,
         29,
         62,
         117,
         78,
         65,
         21,
         111,
         72,
         60,
         123,
         47,
         66,
         60,
         80,
         63,
         115,
         23,
         87,
         18,
         48,
         60,
         76,
         65,
         46,
         81,
         17
      };
   }

   private static byte[] m127() {
      return new byte[]{-108, -85, 38, 86, 126, 90, 37, 122, 33, 4, 40, 112, 117, 101};
   }

   private static int m128(int var0, int var1) {
      return var1 ^ var0;
   }
}
