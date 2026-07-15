package a.core.render.fonts;

import java.awt.Color;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import jdk.nashorn.api.scripting.JSObject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C204 implements C387 {
   private static int f1192;
   private transient int f1193;
   private static String f1194 = ByteBuffer.wrap(m1028()).asCharBuffer().toString();
   private static String[] f1195 = new String[17];

   public C204() {
      int var4 = 1156319609;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 92870326:
            case 536347472:
               this.f1193 = 1373287146 ^ f1192;
               return;
            case 500862416:
            default:
               throw new RuntimeException();
            case 1471461635:
         }
      }
   }

   private C407 m1026() {
      int var7 = 46873025;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 374984200) {
         var7 = 740732943;
         if (!C296.customFont.isEnabled()) {
            var7 = m1029(var7, 1087815117);
            IFontRenderer var17 = mc.fontRendererObj;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1736470035) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1736470035) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != (787510532 ^ var7));

               int var16 = 1777016709 ^ var7;
               throw new RuntimeException("double");
            }

            int var15 = 602017610 ^ var7;
            return var17;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1630896249) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -582307414) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 963723098
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1630896249
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 394806995
            );

            throw new RuntimeException("double");
         }

         var7 = 122874617;
         C213 var3 = tenacityFont20;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 982996936) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 982996936) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 371065257);

            throw new IOException("double");
         }

         var7 = m1029(var7, 386961019);

         try {
            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7) != 260092665) {
               throw null;
            }

            throw new IOException();
         } catch (IOException var8) {
            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var7)) {
               case -2112674800:
                  var7 = m1029(var7, 1586193152);
                  break;
               case -582307414:
                  var7 = m1029(var7, 358633911);
                  break;
               default:
                  throw new IOException("Error in hash");
            }
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1984445458) {
            int var14 = 31130890 ^ var7;
            return var3;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 374984200) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (448843658 ^ var7)) {
            int var10000 = 1048861024 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1984445458 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (391837491 ^ var7)) {
               var10000 = 1535197308 ^ var7;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public void drawBoundingBox(EntityLivingBase var1, Color var2) {
      int var12 = 358093160;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1430222016) {
         var12 = 1066940426;
         float var8 = var2.getAlpha();
         float var9 = var8 / 255.0F;
         C333.renderBoundingBox(var1, var2, var9);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -54411183) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -54411183) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 2013099428);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1751011298) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1390917400
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1430222016
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 535618517
         );

         throw new IllegalAccessException();
      }
   }

   public C264 createFramebuffer() {
      int var4 = 676293434;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1115380177) {
         return new C264();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -957388519) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 478967810
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1115380177
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 993465204
         );

         throw new IllegalAccessException();
      }
   }

   public C456 newContinualAnimation() {
      int var4 = 422617663;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -914025992) {
         return new C456();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -914025992) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 59167634
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -275721399
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1583917219
         );

         throw new IOException();
      }
   }

   public Color applyOpacity(Color var1, float var2) {
      int var8 = 2098229831;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -394030533) {
         return C132.applyOpacity(var1, var2);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1169960983) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 518439678
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -394030533
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1875803412
         );

         throw new IOException();
      }
   }

   public Color interpolateColors(Color var1, Color var2, float var3) {
      int var10 = 1591214256;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -155187838) {
         return C132.interpolateColorC(var1, var2, var3);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1936892550) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 896029581
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -155187838
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1413837785
         );

         throw new IllegalAccessException();
      }
   }

   public void drawGradientRect(float var1, float var2, float var3, float var4, float var5, Color var6, Color var7, Color var8, Color var9) {
      int var21 = 802597720;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 2125814465) {
         var21 = 1080296042;
         C475.drawGradient(var1, var2, var3, var4, var5, var6, var7, var8, var9);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 52433746) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 2125814465) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (68703325 ^ var21)) {
            int var10000 = 843619127 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -225527493 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1930763212 ^ var21)) {
               var10000 = 1275433059 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 52433746 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1815209332 ^ var21)) {
                  var10000 = 37079646 ^ var21;
                  throw new IOException();
               }
            }
         }
      }
   }

   public void drawGradientRectHorizontal(float var1, float var2, float var3, float var4, float var5, Color var6, Color var7) {
      int var17 = 1692252749;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 653120107) {
         var17 = 984592591;
         C475.drawGradientLR(var1, var2, var3, var4, var5, var6, var7);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -713193863) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1498879880) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (836603279 ^ var17)) {
            int var10000 = 2036510401 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 653120107 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1284277242 ^ var17)) {
               var10000 = 191257913 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -713193863 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (968565553 ^ var17)) {
                  var10000 = 1246018465 ^ var17;
                  throw new IOException();
               }
            }
         }
      }
   }

   public void drawGradientRectVertical(float var1, float var2, float var3, float var4, float var5, Color var6, Color var7) {
      int var17 = 860248391;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1707947463) {
         var17 = 1864548543;
         C475.drawGradientTB(var1, var2, var3, var4, var5, var6, var7);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 2031486459) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 2031486459) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 745701277
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1063351910
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 14843800
            );

            throw new IllegalAccessException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1707947463) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 613511080);

         throw new IOException("double");
      }
   }

   public void applyGradient(float var1, float var2, float var3, float var4, float var5, Color var6, Color var7, Color var8, Color var9, JSObject var10) {
      int var24 = 332685945;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1633479736) {
         var24 = 83766399;
         Runnable var21 = () -> {
            int var8x = 311345171;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == -1804205928) {
               Object[] var5x = new Object[0];
               var10.call(null, var5x);
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 564227864) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 1675645275
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != -1804205928
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 1708235073
               );

               throw new IOException();
            }
         };
         C475.applyGradient(var1, var2, var3, var4, var5, var6, var7, var8, var9, var21);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 670131192) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 670131192) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (2047085002 ^ var24)) {
            int var10000 = 1343396325 ^ var24;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1633479736 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (918089588 ^ var24)) {
               var10000 = 1382072916 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1849451838 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1828893692 ^ var24)) {
                  var10000 = 472673520 ^ var24;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void drawGradientRoundedRect(float var1, float var2, float var3, float var4, float var5, Color var6, Color var7, Color var8, Color var9) {
      int var21 = 525343430;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -92219856) {
         var21 = 434246456;
         C438.drawGradientRound(var1, var2, var3, var4, var5, var6, var7, var8, var9);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -820995648) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -820995648) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1890850910 ^ var21)) {
            int var10000 = 1113856007 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -92219856 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1057406643 ^ var21)) {
               var10000 = 1011406307 ^ var21;
               throw new IOException();
            }
         }
      }
   }

   public void drawGradientRoundHorizontal(float var1, float var2, float var3, float var4, float var5, Color var6, Color var7) {
      int var17 = 1372019936;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1908742398) {
         var17 = 1844395921;
         C438.drawGradientHorizontal(var1, var2, var3, var4, var5, var6, var7);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1870265483) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1908742398) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (75845679 ^ var17)) {
            int var10000 = 309665159 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1870265483 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1648136373 ^ var17)) {
               var10000 = 958890969 ^ var17;
               throw new IllegalAccessException();
            }
         }
      }
   }

   public void drawGradientRoundVertical(float var1, float var2, float var3, float var4, float var5, Color var6, Color var7) {
      int var17 = 1979895213;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1340707477) {
         var17 = 465377670;
         C438.drawGradientVertical(var1, var2, var3, var4, var5, var6, var7);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -571945936) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1340707477) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1765324954 ^ var17)) {
            int var10000 = 1425323166 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -571945936 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1356120512 ^ var17)) {
               var10000 = 1910163250 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -794522133 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1649133997 ^ var17)) {
                  var10000 = 1150572248 ^ var17;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void drawRoundedRect(float var1, float var2, float var3, float var4, float var5, Color var6) {
      int var15 = 1235980016;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1297905538) {
         var15 = 606500629;
         C438.drawRound(var1, var2, var3, var4, var5, var6);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 557037737) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 557037737) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 732248689
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -966557998
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 2034798035
            );

            throw new RuntimeException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1297905538) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 709005564);

         throw new IOException("double");
      }
   }

   public void drawRect(float var1, float var2, float var3, float var4, Color var5) {
      int var22 = 2007126181;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1122859733) {
         var22 = 1619978670;
         double var11 = var1;
         double var13 = var2;
         double var15 = var3;
         double var17 = var4;
         int var19 = var5.getRGB();
         Gui.drawRect2(var11, var13, var15, var17, var19);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 74927475) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 74927475) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1427348945 ^ var22)) {
            int var10000 = 782303309 ^ var22;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1122859733 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1453437426 ^ var22)) {
               var10000 = 508031378 ^ var22;
               throw new IllegalAccessException();
            }
         }
      }
   }

   public void renderItem(int var1, int var2, int var3) {
      int var18 = 1989528507;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1263641125) {
         var18 = 1823895782;
         Container var10 = mc.thePlayer.inventoryContainer;
         ItemStack var8 = var10.getSlot(var1).getStack();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1706264371) {
            var18 = 2082777487;
            RenderHelper.enableGUIStandardItemLighting();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -517649285) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -517649285) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1629043118);

               throw new IllegalAccessException("double");
            }

            var18 = 2126348861;
            RenderItem var14 = mc.getRenderItem();
            var14.renderItemAndEffectIntoGUI(var8, var2, var3);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -169078293) {
               var18 = 305961292;
               RenderHelper.disableStandardItemLighting();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1847276960) {
                  return;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1847276960) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 142237413
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1578384629
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1794487674
               );

               throw new RuntimeException("double");
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -169078293) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (695991470 ^ var18)) {
               int var10000 = 485827613 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1706264371 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (191340526 ^ var18)) {
                  var10000 = 1879989772 ^ var18;
                  throw new RuntimeException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1263641125) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1817233102);

         throw new RuntimeException("double");
      }
   }

   public float getPartialTicks() {
      int var6 = 175082958;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1400663664) {
         return mc.timer.renderPartialTicks;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 370568011) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1899225884
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1400663664
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 357658599
         );

         throw new RuntimeException();
      }
   }

   public void scissorStart(double var1, double var3, double var5, double var7) {
      int var18 = 200162481;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1601299848) {
         var18 = 1512854976;
         C333.scissorStart(var1, var3, var5, var7);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -782062078) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1601299848) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (583753878 ^ var18)) {
            int var10000 = 1133398822 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1966435797 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (2022708920 ^ var18)) {
               var10000 = 1834802644 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -782062078 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (2093799112 ^ var18)) {
                  var10000 = 1630433302 ^ var18;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void scissorEnd() {
      int var3 = 1938407840;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) == -1672606461) {
         var3 = 1626428061;
         C333.scissorEnd();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) == 126522603) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 126522603) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) == (446690815 ^ var3)) {
            int var10000 = 1044135551 ^ var3;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) == -1672606461 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) == (346645571 ^ var3)) {
               var10000 = 224484004 ^ var3;
               throw new IllegalAccessException();
            }
         }
      }
   }

   public void drawEntity3D(int var1, int var2, int var3, float var4, float var5, EntityLivingBase var6) {
      int var15 = 943005750;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1045888591) {
         var15 = 238628554;
         GuiInventory.drawEntityOnScreen(var1, var2, var3, var4, var5, var6);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1909028432) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1909028432) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 871048619);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1045888591) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1135868264
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1225019325
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1527771021
         );

         throw new IllegalAccessException();
      }
   }

   public void drawEntity2D(float var1, float var2, float var3, float var4, EntityLivingBase var5) {
      int var27 = 471916860;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -519632416) {
         label88: {
            var27 = 54697794;
            if (var5 instanceof AbstractClientPlayer) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 437582352) {
                  var27 = 535985850;
                  TextureManager var18 = mc.getTextureManager();
                  ResourceLocation var23 = ((AbstractClientPlayer)var5).getLocationSkin();
                  var18.bindTexture(var23);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -7080496) {
                     break label88;
                  }

                  var27 = 306371939;
                  GL11.glEnable(3042);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1843991784) {
                     break label88;
                  }

                  var27 = 598457918;
                  C333.resetColor();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 492696049) {
                     var27 = 682662177;
                     Gui.drawScaledCustomSizeModalRect(var1, var2, 8.0F, 8.0F, 8.0F, 8.0F, var3, var4, 64.0F, 64.0F);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1166330121) {
                        var27 = 943638147;
                        GL11.glDisable(3042);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1040829415) {
                           return;
                        }
                     }
                  }
               }
            } else {
               label75:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                     case 51279375:
                     case 1497706686:
                        return;
                     case 53167479:
                     default:
                        break label75;
                     case 1078565973:
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1040829415) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (198186273 ^ var27)) {
                  int var10000 = 1845344424 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 437582352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1499289387 ^ var27)) {
                     var10000 = 438491567 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1166330121 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (231145019 ^ var27)) {
                        var10000 = 50634077 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 492696049 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1719918322 ^ var27)) {
                           var10000 = 104253621 ^ var27;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1843991784) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (271870168 ^ var27)) {
               int var33 = 925723897 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -7080496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (976799008 ^ var27)) {
                  var33 = 795376511 ^ var27;
                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -519632416) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 701176841
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1018462504
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 910548502
         );

         throw new IOException("double");
      }
   }

   public float getScaledWidth() {
      int var7 = 1289236990;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1723961330) {
         Minecraft var2 = mc;
         ScaledResolution var1 = new ScaledResolution(var2);
         return var1.getScaledWidth();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 2036112506) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1262610219
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1723961330
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 827525964
         );

         throw new IOException();
      }
   }

   public float getScaledHeight() {
      int var7 = 1419131238;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1531851982) {
         Minecraft var2 = mc;
         ScaledResolution var1 = new ScaledResolution(var2);
         return var1.getScaledHeight();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 210651736) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1142276268
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1531851982
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1977108932
         );

         throw new RuntimeException();
      }
   }

   public C231 createShaderUtil(String var1) {
      int var6 = 79041113;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 632328904) {
         return new C231(var1);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 632328904) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 523573744
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 329280200
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1465209812
         );

         throw new IllegalAccessException();
      }
   }

   public void bindMinecraftFramebuffer() {
      int var6 = 1964106111;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1467020293) {
         var6 = 1605378402;
         Framebuffer var3 = mc.getFramebuffer();
         boolean var2 = false;
         var3.bindFramebuffer(var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -41874670) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -41874670) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1074413506 ^ var6)) {
            int var10000 = 879939852 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1035098934 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1093198836 ^ var6)) {
               var10000 = 1460366024 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1467020293 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (273950464 ^ var6)) {
                  var10000 = 1387698233 ^ var6;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   static {
      f1195[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f1195[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f1195[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f1195[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f1195[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f1195[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f1195[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f1195[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f1195[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f1195[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f1195[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f1195[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f1195[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f1195[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f1195[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f1195[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f1195[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(7203642842070254615L).nextInt();
      f1192 = 1551284614 ^ var3;
   }

   public static String parlymbnvb(byte[] var0, int var1) {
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
      String var29 = f1194;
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

   private static byte[] m1028() {
      return new byte[0];
   }

   private static int m1029(int var0, int var1) {
      return var1 ^ var0;
   }
}
