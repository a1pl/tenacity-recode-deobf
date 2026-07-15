package a.core.render.textures;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C142 extends GuiButton {
   private float f812;
   private final C313[] f813;
   private float f814;
   public boolean dragging;
   private static int f815;
   private transient int f816;
   private static String[] f817 = new String[15];

   public C142(int var1, int var2, int var3, int var4, int var5) {
      int var50 = Math.max(var4, 110);
      super(var1, var2, var3, var50, var5, "");
      int var55 = 415993097;
      this.f816 = 287249790 ^ f815;
      var55 = m707(var55, 267225906);
      var55 = 673078409 ^ var55;
      int var21 = C313.values().length;
      List var34 = Arrays.asList(C313.values());
      C313 var44 = C313.getProtocolCollectionById(47);
      int var35 = var34.indexOf(var44);
      float var23 = var21 - var35;
      float var38 = C313.values().length;
      float var24 = var23 / var38;
      this.f812 = var24;
      var55 = 1158852448 ^ var55;
      C313[] var25 = C313.values();
      this.f813 = var25;
      var55 = 383331336 ^ var55;
      Collections.reverse(Arrays.asList(this.f813));
      var55 = 810549554 ^ var55;
      float var27 = this.f812;
      this.f814 = var27;
      var55 = 1190024629 ^ var55;
      C313[] var29 = this.f813;
      float var40 = this.f814;
      int var47 = this.f813.length;
      float var49 = var47 - 1;
      int var42 = (int)(var40 * var49);
      String var32 = var29[var42].getVersion().getName();
      this.displayString = var32;
      int var10000 = 821131704 ^ var55;
   }

   @Override
   public void drawButton(Minecraft var1, int var2, int var3) {
      int var10 = 1276737336;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1623964098) {
         var10 = 32140832;
         super.drawButton(var1, var2, var3);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 257126656) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1388307679) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1192896661 ^ var10)) {
            int var10000 = 1688390378 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 257126656 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1037963633 ^ var10)) {
               var10000 = 1173391656 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1623964098 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (911447039 ^ var10)) {
                  var10000 = 1986388986 ^ var10;
                  throw new IOException();
               }
            }
         }
      }
   }

   @Override
   protected int getHoverState(boolean var1) {
      int var5 = 864580933;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1673287127) {
         return 0;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1673287127) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 751230827
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2096573776
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 245133461
         );

         throw new IllegalAccessException();
      }
   }

   @Override
   protected void mouseDragged(Minecraft var1, int var2, int var3) {
      int var113;
      label150: {
         label149: {
            label148: {
               var113 = 2088415376;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == -472546173) {
                  var113 = 54363746;
                  if (!this.visible) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var113)) {
                           case 50966214:
                           case 1037838772:
                              return;
                           case 610851351:
                           default:
                              break label148;
                           case 979108182:
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != 434909968) {
                     break label149;
                  }

                  var113 = 230081654;
                  if (this.dragging) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != 1840653232) {
                        break label149;
                     }

                     var113 = 410993943;
                     int var51 = this.xPosition;
                     byte var7 = 4;
                     int var52 = var51 + var7;
                     float var25 = var2 - var52;
                     int var54 = this.width;
                     byte var80 = 8;
                     float var56 = var54 - var80;
                     float var26 = var25 / var56;
                     this.f814 = var26;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != -1007015752) {
                        break label150;
                     }

                     var113 = 846624858;
                     float var28 = this.f814;
                     float var29 = MathHelper.clamp_float(var28, 0.0F, 1.0F);
                     this.f814 = var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != -1816935727) {
                        break label150;
                     }

                     var113 = 807010816;
                     float var31 = this.f814;
                     this.f812 = var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != -2133848063) {
                        break label150;
                     }

                     var113 = 1715994555;
                     C313[] var33 = this.f813;
                     float var59 = this.f814;
                     int var84 = this.f813.length;
                     byte var8 = 1;
                     float var86 = var84 - var8;
                     int var61 = (int)(var59 * var86);
                     String var36 = var33[var61].getVersion().getName();
                     this.displayString = var36;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != 843054555) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != 843054555) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != 782310115);

                        throw new RuntimeException("double");
                     }

                     var113 = 1710759012;
                     C28 var18 = C28.getInstance();
                     C313[] var38 = this.f813;
                     float var63 = this.f814;
                     int var89 = this.f813.length;
                     byte var103 = 1;
                     float var91 = var89 - var103;
                     int var65 = (int)(var63 * var91);
                     int var41 = var38[var65].getVersion().getVersion();
                     var18.setVersion(var41);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != 801170211) {
                        break label150;
                     }

                     var113 = 59012751;
                  } else {
                     label140:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var113)) {
                           case 177344786:
                              var113 = 59012751;
                              break label140;
                           case 274523501:
                              break;
                           case 1829173786:
                              break label140;
                           case 1982740676:
                           default:
                              break label150;
                        }
                     }
                  }

                  TextureManager var20 = var1.getTextureManager();
                  ResourceLocation var42 = buttonTextures;
                  var20.bindTexture(var42);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != 472102008) {
                     break label148;
                  }

                  var113 ^= 14389492;
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != 452932568) {
                     break label148;
                  }

                  var113 ^= 1411900203;
                  int var45 = this.xPosition;
                  float var68 = this.f814;
                  int var94 = this.width;
                  byte var104 = (byte)(1467483480 ^ var113);
                  float var96 = var94 - var104;
                  int var70 = (int)(var68 * var96);
                  int var46 = var45 + var70;
                  int var72 = this.yPosition;
                  byte var97 = (byte)(1467483472 ^ var113);
                  byte var105 = (byte)(1467483410 ^ var113);
                  byte var9 = (byte)(1467483476 ^ var113);
                  byte var10 = (byte)(1467483460 ^ var113);
                  this.drawTexturedModalRect(var46, var72, var97, var105, var9, var10);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != -1145034110) {
                     break label150;
                  }

                  var113 = 1270400161 ^ var113;
                  int var48 = this.xPosition;
                  float var74 = this.f814;
                  int var99 = this.width;
                  byte var106 = (byte)(482394617 ^ var113);
                  float var101 = var99 - var106;
                  int var76 = (int)(var74 * var101);
                  int var49 = var48 + var76;
                  byte var77 = (byte)(482394613 ^ var113);
                  int var50 = var49 + var77;
                  int var79 = this.yPosition;
                  short var102 = (short)(482394421 ^ var113);
                  byte var107 = (byte)(482394547 ^ var113);
                  byte var108 = (byte)(482394613 ^ var113);
                  byte var109 = (byte)(482394597 ^ var113);
                  this.drawTexturedModalRect(var50, var79, var102, var107, var108, var109);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == -435810424) {
                     int var116 = 1668784328 ^ var113;
                     return;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != -472546173) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (1077289244 ^ var113)) {
                     int var10000 = 68875592 ^ var113;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == -435810424 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (1776962090 ^ var113)) {
                        var10000 = 456269663 ^ var113;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != 452932568) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (1677719775 ^ var113)) {
                  int var125 = 238510807 ^ var113;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == 472102008 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (972625388 ^ var113)) {
                     var125 = 1014665607 ^ var113;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != 1840653232) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (1423178288 ^ var113)) {
               int var123 = 445668938 ^ var113;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == 434909968 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (1881016168 ^ var113)) {
                  var123 = 109151300 ^ var113;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) != -1816935727) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (1034724475 ^ var113)) {
            int var117 = 1635485642 ^ var113;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == -1007015752 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (2043986579 ^ var113)) {
               var117 = 961718944 ^ var113;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == -2133848063 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (42690920 ^ var113)) {
                  var117 = 799421804 ^ var113;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == -1145034110 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (1911990149 ^ var113)) {
                     var117 = 1514739938 ^ var113;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == 801170211 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (88553287 ^ var113)) {
                        var117 = 1724010650 ^ var113;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == -38073909 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var113) == (1675525185 ^ var113)) {
                           var117 = 297807682 ^ var113;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean mousePressed(Minecraft var1, int var2, int var3) {
      int var72;
      label96: {
         var72 = 915072012;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1269358495) {
            var72 = 250688876;
            if (!super.mousePressed(var1, var2, var3)) {
               var72 = m707(var72, 126909579);
               return (boolean)((byte)(157370855 ^ var72));
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 2005511008) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 2145799603) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1147556274
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 2005511008
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 620761399
               );

               throw new IllegalAccessException("double");
            }

            var72 = 989776122;
            int var39 = this.xPosition;
            byte var54 = 4;
            int var40 = var39 + var54;
            float var20 = var2 - var40;
            int var42 = this.width;
            byte var55 = 8;
            float var44 = var42 - var55;
            float var21 = var20 / var44;
            this.f814 = var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -671725615) {
               break label96;
            }

            var72 = 50551703;
            float var23 = this.f814;
            float var24 = MathHelper.clamp_float(var23, 0.0F, 1.0F);
            this.f814 = var24;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 404413624) {
               break label96;
            }

            var72 = 1939539297;
            float var26 = this.f814;
            this.f812 = var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1663554805) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1663554805) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1519621455);

               throw new RuntimeException("double");
            }

            var72 = 867057095;
            C313[] var28 = this.f813;
            float var47 = this.f814;
            int var59 = this.f813.length;
            byte var8 = 1;
            float var61 = var59 - var8;
            int var49 = (int)(var47 * var61);
            String var31 = var28[var49].getVersion().getName();
            this.displayString = var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1653477831) {
               var72 = 2136975101;
               C28 var14 = C28.getInstance();
               C313[] var33 = this.f813;
               float var51 = this.f814;
               int var64 = this.f813.length;
               byte var67 = 1;
               float var66 = var64 - var67;
               int var53 = (int)(var51 * var66);
               int var36 = var33[var53].getVersion().getVersion();
               var14.setVersion(var36);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -84068373) {
                  var72 = 1695305583;
                  boolean var37 = true;
                  this.dragging = var37;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 677542779) {
                     return true;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 677542779) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 889337215);

                  throw new IllegalAccessException("double");
               }
               break label96;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1653477831) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1354148984 ^ var72)) {
               int var10000 = 1971724312 ^ var72;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1269358495 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1665258687 ^ var72)) {
                  var10000 = 1251639336 ^ var72;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 404413624) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (2053119813 ^ var72)) {
            int var77 = 578054494 ^ var72;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -84068373 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (733920871 ^ var72)) {
               var77 = 328793458 ^ var72;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -671725615 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (81235813 ^ var72)) {
                  var77 = 2042984582 ^ var72;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 1258966840 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1748520276 ^ var72)) {
                     var77 = 348759518 ^ var72;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void mouseReleased(int var1, int var2) {
      int var7 = 1311634934;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1903144882) {
         var7 = 1691208483;
         boolean var4 = false;
         this.dragging = var4;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 644765979) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1087794701) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (156274092 ^ var7)) {
            int var10000 = 379621945 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1903144882 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (2042880542 ^ var7)) {
               var10000 = 576360992 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 644765979 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (940864133 ^ var7)) {
                  var10000 = 313708745 ^ var7;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public void setVersion(int var1) {
      int var37 = 1017226449;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -452122999) {
         var37 = 1421466033;
         int var9 = C313.values().length;
         List var20 = Arrays.asList(C313.values());
         C313 var29 = C313.getProtocolCollectionById(var1);
         int var21 = var20.indexOf(var29);
         float var11 = var9 - var21;
         float var24 = C313.values().length;
         float var12 = var11 / var24;
         this.f812 = var12;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1513173622) {
            var37 = 1545268125;
            float var14 = this.f812;
            this.f814 = var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -522756886) {
               var37 = 927149972;
               C313[] var16 = this.f813;
               float var26 = this.f814;
               int var32 = this.f813.length;
               byte var6 = 1;
               float var34 = var32 - var6;
               int var28 = (int)(var26 * var34);
               String var19 = var16[var28].getVersion().getName();
               this.displayString = var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1172734815) {
                  return;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -522756886) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1521862826 ^ var37)) {
            int var10000 = 38689325 ^ var37;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1513173622 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1073411811 ^ var37)) {
               var10000 = 786788040 ^ var37;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1833479385 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1018895202 ^ var37)) {
                  var10000 = 520886483 ^ var37;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -452122999 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1600292330 ^ var37)) {
                     var10000 = 1747519859 ^ var37;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1172734815 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (886179215 ^ var37)) {
                        var10000 = 1020713215 ^ var37;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f817[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f817[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f817[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f817[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f817[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f817[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f817[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f817[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f817[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f817[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f817[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f817[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f817[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f817[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f817[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var3 = new Random(3761805327945981945L).nextInt();
      f815 = 153131190 ^ var3;
   }

   public static String ypdhgtnbgi(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m706() {
      return new byte[]{
         108,
         69,
         104,
         76,
         91,
         40,
         95,
         15,
         120,
         34,
         77,
         72,
         26,
         110,
         101,
         108,
         26,
         17,
         47,
         20,
         15,
         89,
         51,
         126,
         15,
         53,
         91,
         64,
         104,
         117,
         126,
         18,
         44,
         41,
         67,
         64,
         66,
         14,
         114,
         96,
         55,
         76,
         43,
         11,
         104,
         7,
         47,
         78,
         72,
         101,
         49,
         8,
         58,
         62,
         52,
         46,
         45,
         98,
         91,
         74,
         111,
         79,
         50,
         114,
         8,
         54,
         25,
         19,
         119,
         64,
         68,
         85,
         30,
         39,
         66,
         75,
         24,
         100,
         37,
         104,
         97,
         25,
         49,
         120,
         66,
         117,
         19,
         3,
         99,
         116,
         27,
         27,
         21,
         48,
         117,
         2,
         21,
         15,
         102,
         26,
         101,
         83,
         17,
         16,
         118,
         108,
         107,
         64,
         25,
         102,
         123,
         32,
         94,
         26
      };
   }

   private static int m707(int var0, int var1) {
      return var0 ^ var1;
   }
}
