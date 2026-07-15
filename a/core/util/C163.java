package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C163 {
   private Vec3 f919;
   private static int f920;
   private transient int f921;
   private static byte[] f922 = m871();
   private static String[] f923 = new String[15];

   public C163() {
      int var10 = 1936610587;
      Vec3 var2 = new Vec3(0.0, 0.0, 0.0);
      this(var2);
      m872(var10, 1266405601);
      this.f921 = 1586094988 ^ f920;
   }

   public C163(Vec3 var1) {
      int var7 = 918329851;
      this.f921 = 1586094988 ^ f920;
      var7 = m872(var7, 19844399);
      var7 = 1332470429 ^ var7;
      this.f919 = var1;
      int var10000 = 1804150698 ^ var7;
   }

   public Vec3 getBase() {
      int var5 = 123599779;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 988798232) {
         return this.f919;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 988798232) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1365383291
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1589192425
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1851255952
         );

         throw new RuntimeException();
      }
   }

   public void setBase(Vec3 var1) {
      int var6 = 2127595711;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -159103493) {
         var6 = 1290560614;
         this.f919 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1734550322) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -159103493) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (650700311 ^ var6)) {
            int var10000 = 1468656151 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1734550322 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (2110464348 ^ var6)) {
               var10000 = 809074753 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 745736024 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1678202004 ^ var6)) {
                  var10000 = 1594237577 ^ var6;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void setBaseFrom(Entity var1) {
      int var14 = 1337048882;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2106456466) {
         var14 = 1336151396;
         double var7 = var1.posX;
         double var9 = var1.posY;
         double var11 = var1.posZ;
         Vec3 var3 = new Vec3(var7, var9, var11);
         this.f919 = var3;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2099276578) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 2099276578) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (493779826 ^ var14)) {
            int var10000 = 486556896 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2106456466 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1168040434 ^ var14)) {
               var10000 = 892333862 ^ var14;
               throw new IllegalAccessException();
            }
         }
      }
   }

   public Vec3 handlePacket(Packet<?> var1, World var2, Entity var3) {
      int var134;
      label291: {
         label290: {
            label319: {
               label288: {
                  var134 = 1162400928;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 709272834) {
                     var134 = 11973906;
                     if (var3 == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 95791248) {
                           return null;
                        }
                        break label291;
                     }

                     label284:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var134)) {
                           case 11225462:
                              var134 = 2010658396;
                              break label284;
                           case 176233517:
                              break;
                           case 1158678464:
                              break label284;
                           case 1972030620:
                           default:
                              break label288;
                        }
                     }

                     if (var1 instanceof S14PacketEntity != (2010658396 ^ var134)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -1094602013) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -1094602013) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != (854635563 ^ var134));

                           int var150 = 924564403 ^ var134;
                           throw new IllegalAccessException("double");
                        }

                        var134 = 1434473273 ^ var134;
                        S14PacketEntity var19 = (S14PacketEntity)var1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 314780457) {
                           var134 ^= 1616270433;
                           Entity var20 = var19.getEntity(var2);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 275875874) {
                              var134 = 1890777505 ^ var134;
                              if (var20 == null) {
                                 m872(var134, 994999172);
                                 return null;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -1780071127) {
                                 break label290;
                              }

                              var134 = 1150625004 ^ var134;
                              int var30 = var20.getEntityId();
                              int var60 = var3.getEntityId();
                              if (var30 != var60) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -1320197557) {
                                    int var10000 = 2145083240 ^ var134;
                                    return null;
                                 }
                              } else {
                                 var134 = m872(var134, 36965229);
                                 Vec3 var32 = this.f919;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -1594935005) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -1989426629) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1608655946 ^ var134)) {
                                          int var146 = 1377409469 ^ var134;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -1594935005
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (665690946 ^ var134)) {
                                             var146 = 630232733 ^ var134;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 var134 = 1784522138 ^ var134;
                                 double var63 = var19.func_149062_c();
                                 double var65 = var63 / 32.0;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -234744336) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -234744336) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != (1147518814 ^ var134));

                                    int var145 = 238268510 ^ var134;
                                    throw new IOException("double");
                                 }

                                 var134 = 631997292 ^ var134;
                                 double var87 = var19.func_149061_d();
                                 double var89 = var87 / 32.0;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -547484015) {
                                    var134 ^= 1835965640;
                                    double var107 = var19.func_149064_e();
                                    double var109 = var107 / 32.0;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -1272256302) {
                                       var134 = 1848525235 ^ var134;
                                       Vec3 var21 = var32.addVector(var65, var89, var109);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -984029879) {
                                          break label291;
                                       }

                                       var134 = 1623983868 ^ var134;
                                       this.f919 = var21;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -1019686230) {
                                          int var144 = 326257902 ^ var134;
                                          return var21;
                                       }
                                       break label290;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        var134 = m872(var134, 1482845515);
                        if (var1 instanceof S18PacketEntityTeleport == (800742167 ^ var134)) {
                           var134 = 881543862 ^ var134;
                           if (var1 instanceof S0FPacketSpawnMob == (456200609 ^ var134)) {
                              m872(var134, 459444557);
                              return null;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -645362424) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -645362424) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != (569009362 ^ var134));

                              int var175 = 1547209842 ^ var134;
                              throw new IOException("double");
                           }

                           var134 = 862918261 ^ var134;
                           S0FPacketSpawnMob var127 = (S0FPacketSpawnMob)var1;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != 1123040929) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != 43779936) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1841041072 ^ var134)) {
                                    int var173 = 1436927097 ^ var134;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 1123040929
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1217738788 ^ var134)) {
                                       var173 = 1337849354 ^ var134;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           var134 = 394415215 ^ var134;
                           int var45 = var127.getEntityID();
                           int var69 = var3.getEntityId();
                           if (var45 != var69) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -18719271) {
                                 int var172 = 1382177871 ^ var134;
                                 return null;
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -18719271) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != (884952165 ^ var134));

                              int var171 = 445204053 ^ var134;
                              throw new IOException("double");
                           }

                           var134 = m872(var134, 151076468);
                           double var75 = var127.getX();
                           double var77 = var75 / 32.0;
                           double var93 = var127.getY();
                           double var95 = var93 / 32.0;
                           double var113 = var127.getZ();
                           double var115 = var113 / 32.0;
                           Vec3 var46 = new Vec3(var77, var95, var115);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -1226068359) {
                              var134 = 1877194574 ^ var134;
                              this.f919 = var46;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -906619894) {
                                 int var170 = 538432522 ^ var134;
                                 return var46;
                              }
                              break label319;
                           }
                           break label288;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != 2110970041) {
                           break label319;
                        }

                        var134 = 463422869 ^ var134;
                        S18PacketEntityTeleport var128 = (S18PacketEntityTeleport)var1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -1591151599) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -1591151599) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1247312369 ^ var134)) {
                                 int var163 = 399164220 ^ var134;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -917982117
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (267918719 ^ var134)) {
                                    var163 = 222751623 ^ var134;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 1335204104
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1374837130 ^ var134)) {
                                       var163 = 600125493 ^ var134;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }

                        var134 = 377435327 ^ var134;
                        int var53 = var128.getEntityId();
                        int var72 = var3.getEntityId();
                        if (var53 != var72) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 315707881) {
                              int var151 = 1400328826 ^ var134;
                              return null;
                           }
                        } else {
                           var134 = m872(var134, 417185010);
                           double var81 = var128.getX();
                           double var83 = var81 / 32.0;
                           double var101 = var128.getY();
                           double var103 = var101 / 32.0;
                           double var121 = var128.getZ();
                           double var123 = var121 / 32.0;
                           Vec3 var55 = new Vec3(var83, var103, var123);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -734218631) {
                              var134 = 2119052228 ^ var134;
                              this.f919 = var55;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 642639962) {
                                 int var162 = 769627063 ^ var134;
                                 return var55;
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != 642639962) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != (288978815 ^ var134));

                              int var161 = 1576065050 ^ var134;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -734218631) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (413772716 ^ var134)) {
                        int var152 = 2139175452 ^ var134;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 709272834 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1975452429 ^ var134)) {
                           var152 = 204048276 ^ var134;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -1320197557 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (842931326 ^ var134)) {
                              var152 = 1681925579 ^ var134;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 275875874 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1741250404 ^ var134)) {
                                 var152 = 979815974 ^ var134;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 1844494243
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (395951469 ^ var134)) {
                                    var152 = 572018320 ^ var134;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 314780457
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (751671164 ^ var134)) {
                                       var152 = 218808775 ^ var134;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 315707881
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1262673035 ^ var134)) {
                                          var152 = 1998076888 ^ var134;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -1272256302
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1193375622 ^ var134)) {
                                             var152 = 7734941 ^ var134;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -547484015
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1123703807 ^ var134)) {
                                                var152 = 121527848 ^ var134;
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

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -1226068359) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != (790334539 ^ var134));

               int var166 = 2143882852 ^ var134;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != 1487582682) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1430563575 ^ var134)) {
                  int var167 = 1436684827 ^ var134;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 2110970041 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1512603817 ^ var134)) {
                     var167 = 1807533165 ^ var134;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -906619894 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1599837540 ^ var134)) {
                        var167 = 245655749 ^ var134;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -1019686230) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (782978678 ^ var134)) {
               int var148 = 1179455570 ^ var134;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == -1780071127 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (628887321 ^ var134)) {
                  var148 = 1543809107 ^ var134;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) != -984029879) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (1333599068 ^ var134)) {
            int var176 = 1770657077 ^ var134;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == 95791248 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var134) == (2092407889 ^ var134)) {
               var176 = 229293464 ^ var134;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static {
      f923[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f923[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f923[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f923[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f923[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f923[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f923[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f923[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f923[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f923[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f923[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f923[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f923[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f923[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f923[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var3 = new Random(-2017648710974609775L).nextInt();
      f920 = 2120578344 ^ var3;
   }

   public static String lvuddudlpz(byte[] var0, int var1) {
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
         byte[] var27 = f922;
         int var35 = f922.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m871() {
      return new byte[]{
         53,
         23,
         38,
         5,
         96,
         1,
         87,
         127,
         77,
         119,
         123,
         61,
         96,
         23,
         49,
         42,
         54,
         92,
         8,
         110,
         121,
         120,
         7,
         52,
         87,
         55,
         108,
         98,
         88,
         70,
         112,
         40,
         9,
         108,
         18,
         30,
         100,
         105,
         22,
         109,
         20,
         48,
         83,
         111,
         86,
         87,
         62,
         8,
         46,
         84,
         69,
         53,
         43,
         93,
         83,
         27,
         113,
         121,
         38,
         71,
         95,
         105,
         24,
         82,
         8,
         11,
         106,
         48,
         121,
         14,
         49,
         44,
         110,
         7,
         100,
         54,
         59,
         127,
         97,
         102
      };
   }

   private static int m872(int var0, int var1) {
      return var1 ^ var0;
   }
}
