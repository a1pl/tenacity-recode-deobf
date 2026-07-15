package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C376 implements C387 {
   private static int f2294;
   private transient int f2295;
   private static String f2296 = ByteBuffer.wrap(m2319()).asCharBuffer().toString();
   private static String[] f2297 = new String[15];

   public C376() {
      int var4 = 522879058;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 207767476:
            case 260830628:
               this.f2295 = 1633112830 ^ f2294;
               return;
            case 1753240896:
            default:
               throw new RuntimeException();
            case 1816221099:
         }
      }
   }

   public void respawn() {
      int var5 = 559859949;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 183912297) {
         var5 = 814736971;
         mc.thePlayer.respawnPlayer();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -2072038823) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -80238079) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1715900998
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -2072038823
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1786543473
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 183912297) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1998882597);

         throw new IOException("double");
      }
   }

   public void swingItem() {
      int var5 = 277810068;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -2072486752) {
         var5 = 2131369522;
         mc.thePlayer.swingItem();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -128913005) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -128913005) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1072970403
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -503432967
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 911962037
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -2072486752) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 196491775);

         throw new RuntimeException("double");
      }
   }

   public void setPitch(double var1) {
      int var10 = 910622541;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1304954263) {
         var10 = 344656203;
         EntityPlayerSP var6 = mc.thePlayer;
         float var7 = (float)var1;
         var6.rotationPitch = var7;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1537717672) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1537717672) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1652789840);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1304954263) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 12237184
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 573854624
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 358349462
         );

         throw new RuntimeException();
      }
   }

   public void setYaw(double var1) {
      int var10 = 1009989408;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -510019327) {
         var10 = 136324367;
         EntityPlayerSP var6 = mc.thePlayer;
         float var7 = (float)var1;
         var6.rotationYaw = var7;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1090594936) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -644209885) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (892370011 ^ var10)) {
            int var10000 = 124210830 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1090594936 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1685881230 ^ var10)) {
               var10000 = 508143373 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -510019327 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (606984394 ^ var10)) {
                  var10000 = 1628866804 ^ var10;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public void setMotionX(double var1) {
      int var9 = 518711041;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -145278968) {
         var9 = 2140982654;
         EntityPlayerSP var6 = mc.thePlayer;
         var6.motionX = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -52007949) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -52007949) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 613383886);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -145278968) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 102118163
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 694171096
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 411338433
         );

         throw new RuntimeException();
      }
   }

   public void setMotionY(double var1) {
      int var9 = 515175880;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -173560256) {
         var9 = 1498810644;
         EntityPlayerSP var6 = mc.thePlayer;
         var6.motionY = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -894416734) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1649757202) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1551236651 ^ var9)) {
            int var10000 = 153550400 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -894416734 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1519621434 ^ var9)) {
               var10000 = 1679149739 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -173560256 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1124369015 ^ var9)) {
                  var10000 = 592863071 ^ var9;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void setMotionZ(double var1) {
      int var9 = 1991351346;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1249058413) {
         var9 = 609849459;
         EntityPlayerSP var6 = mc.thePlayer;
         var6.motionZ = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 583828377) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 583828377) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1903191890 ^ var9)) {
            int var10000 = 1211081162 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 857990816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (760489029 ^ var9)) {
               var10000 = 477266171 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1249058413 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (77665361 ^ var9)) {
                  var10000 = 157925662 ^ var9;
                  throw new IOException();
               }
            }
         }
      }
   }

   public void setPosition(double var1, double var3, double var5) {
      int var17 = 1216576687;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1142678906) {
         var17 = 964354083;
         EntityPlayerSP var14 = mc.thePlayer;
         var14.setPosition(var1, var3, var5);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -875101927) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1142678906) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1853885658 ^ var17)) {
            int var10000 = 1472159465 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -875101927 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (375821598 ^ var17)) {
               var10000 = 833542230 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -2096198503 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (886196667 ^ var17)) {
                  var10000 = 1686770935 ^ var17;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public void jump() {
      int var5 = 1504753655;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -846872646) {
         var5 = 374213765;
         mc.thePlayer.jump();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1301257176) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -635663096) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 412299761
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1301257176
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1743160778
            );

            throw new RuntimeException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -846872646) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1999009509);

         throw new RuntimeException("double");
      }
   }

   public void setSpeed(double var1) {
      int var6 = 288008887;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1990896200) {
         var6 = 1076032240;
         C287.setSpeed(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 18323330) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1990896200) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (662947653 ^ var6)) {
            int var10000 = 1845751644 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 18323330 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1070252219 ^ var6)) {
               var10000 = 214445460 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -652327917 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (712536443 ^ var6)) {
                  var10000 = 471821509 ^ var6;
                  throw new IOException();
               }
            }
         }
      }
   }

   public void setSneaking(boolean var1) {
      int var7 = 951519121;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -977781623) {
         var7 = 76418707;
         EntityPlayerSP var4 = mc.thePlayer;
         var4.setSneaking(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 611349656) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 611349656) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (936896429 ^ var7)) {
            int var10000 = 1465479645 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -977781623 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1766236329 ^ var7)) {
               var10000 = 1274012792 ^ var7;
               throw new IOException();
            }
         }
      }
   }

   public void setSprinting(boolean var1) {
      int var7 = 649744836;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 902991393) {
         var7 = 1910136681;
         EntityPlayerSP var4 = mc.thePlayer;
         var4.setSprinting(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1898775733) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1898775733) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 493984429
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 2003912706
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1906230625
            );

            throw new IllegalAccessException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 902991393) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 27270215);

         throw new IllegalAccessException("double");
      }
   }

   public void setFallDistance(double var1) {
      int var10 = 1289383349;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1725132202) {
         var10 = 656273433;
         EntityPlayerSP var6 = mc.thePlayer;
         float var7 = (float)var1;
         var6.setFallDistance(var7);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 955220169) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1548893702) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1283218003 ^ var10)) {
            int var10000 = 386375350 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1725132202 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (537390048 ^ var10)) {
               var10000 = 2116204817 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 955220169 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1067557096 ^ var10)) {
                  var10000 = 381386742 ^ var10;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void leftClick() {
      int var4 = 996775334;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -615731919) {
         var4 = 311021296;
         mc.clickMouse();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1806796928) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1736899077) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (914969946 ^ var4)) {
            int var10000 = 1838897346 ^ var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1806796928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (445188094 ^ var4)) {
               var10000 = 1482018163 ^ var4;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -615731919 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (1506028414 ^ var4)) {
                  var10000 = 1173545366 ^ var4;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void rightClick() {
      int var4 = 2095469988;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -416109277) {
         var4 = 102523932;
         mc.rightClickMouse();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 820191456) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 820191456) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (443993195 ^ var4)) {
            int var10000 = 825443167 ^ var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -416109277 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (697883689 ^ var4)) {
               var10000 = 1669248697 ^ var4;
               throw new IOException();
            }
         }
      }
   }

   public void setHeldItemSlot(int var1) {
      int var8 = 752382012;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1724088801) {
         var8 = 2125596271;
         InventoryPlayer var5 = mc.thePlayer.inventory;
         var5.currentItem = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -175099013) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1724088801) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1268329718 ^ var8)) {
            int var10000 = 1954095879 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1880691312 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1567306259 ^ var8)) {
               var10000 = 1040079375 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -175099013 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (941048632 ^ var8)) {
                  var10000 = 974393629 ^ var8;
                  throw new IOException();
               }
            }
         }
      }
   }

   public void sendMessage(String var1) {
      int var7 = 782140416;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1962156033) {
         var7 = 2103034799;
         EntityPlayerSP var4 = mc.thePlayer;
         var4.sendChatMessage(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -355590789) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -355590789) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1220828088 ^ var7)) {
            int var10000 = 238893899 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1962156033 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (2052819149 ^ var7)) {
               var10000 = 1010841831 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1126211338 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (685161440 ^ var7)) {
                  var10000 = 1218235723 ^ var7;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public boolean collidedHorizontally() {
      int var6 = 929742599;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1151993799) {
         return mc.thePlayer.isCollidedHorizontally;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 341669130) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1167333397
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1151993799
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1037887001
         );

         throw new IOException();
      }
   }

   public boolean collidedVertically() {
      int var6 = 1349176029;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -2091493654) {
         return mc.thePlayer.isCollidedVertically;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 110575833) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 67593495
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2091493654
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 288855842
         );

         throw new RuntimeException();
      }
   }

   public boolean collided() {
      int var6 = 1041721448;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -256163007) {
         return mc.thePlayer.isCollided;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -256163007) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 340418000
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1168560112
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 555466638
         );

         throw new RuntimeException();
      }
   }

   public boolean moving() {
      int var4 = 844489090;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1834021871) {
         return C287.isMoving();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 2114423611) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 2037818117
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1834021871
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 566909563
         );

         throw new RuntimeException();
      }
   }

   public boolean sneaking() {
      int var6 = 1310765236;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1896187298) {
         return mc.thePlayer.isSneaking();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1896187298) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1214864344
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 834337329
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 339918643
         );

         throw new IllegalAccessException();
      }
   }

   public boolean sprinting() {
      int var6 = 1606509473;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -32826102) {
         return mc.thePlayer.isSprinting();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -32826102) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1134244782
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -741400982
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1187791155
         );

         throw new RuntimeException();
      }
   }

   public boolean eating() {
      int var6 = 359531206;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1418717648) {
         return mc.thePlayer.isEating();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1418717648) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1997620683
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1127493311
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1099756086
         );

         throw new IOException();
      }
   }

   public boolean onGround() {
      int var6 = 310842206;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1808229648) {
         return mc.thePlayer.onGround;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2095705578) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1346085835
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1808229648
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1752009623
         );

         throw new RuntimeException();
      }
   }

   public boolean airBorne() {
      int var6 = 2069826923;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -621253797) {
         return mc.thePlayer.isAirBorne;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -115027807) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2035312742
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -621253797
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 486480515
         );

         throw new IOException();
      }
   }

   public boolean onLadder() {
      int var6 = 1265088510;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1530773490) {
         return mc.thePlayer.isOnLadder();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1383258137) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1836607994
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1530773490
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1309492091
         );

         throw new IOException();
      }
   }

   public boolean inWater() {
      int var6 = 1810663795;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1600408475) {
         return mc.thePlayer.isInWater();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 350736848) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 579432940
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1600408475
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1210488106
         );

         throw new IllegalAccessException();
      }
   }

   public boolean inLava() {
      int var6 = 825647585;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1984753911) {
         return mc.thePlayer.isInLava();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1984753911) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1570339765
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -717003862
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1654393278
         );

         throw new RuntimeException();
      }
   }

   public boolean inWeb() {
      int var6 = 1194018006;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 962209458) {
         return mc.thePlayer.isInWeb;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 962209458) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1125362145
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 62424856
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1030884959
         );

         throw new IllegalAccessException();
      }
   }

   public boolean inPortal() {
      int var6 = 1061433450;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -98466991) {
         return mc.thePlayer.inPortal;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -98466991) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 944380028
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1290341318
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1149510225
         );

         throw new RuntimeException();
      }
   }

   public boolean usingItem() {
      int var6 = 1016676919;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -456519239) {
         return mc.thePlayer.isUsingItem();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -456519239) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 251935537
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2069051614
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1000838838
         );

         throw new RuntimeException();
      }
   }

   public boolean burning() {
      int var6 = 1982400159;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1320667909) {
         return mc.thePlayer.isBurning();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -592561704) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2020281865
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1320667909
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 13012597
         );

         throw new IllegalAccessException();
      }
   }

   public boolean dead() {
      int var6 = 2073402347;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -592650405) {
         return mc.thePlayer.isDead;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -592650405) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1172713914
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1519331586
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1398061231
         );

         throw new RuntimeException();
      }
   }

   public boolean isPotionActive(int var1) {
      int var8 = 282082861;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -2038304408) {
         EntityPlayerSP var4 = mc.thePlayer;
         return var4.isPotionActive(var1);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 111151688) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 194338531
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -2038304408
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1758740975
         );

         throw new IllegalAccessException();
      }
   }

   public String name() {
      int var6 = 1344840644;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -2126176734) {
         return mc.thePlayer.getName();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 166746649) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 997509494
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2126176734
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1359142136
         );

         throw new RuntimeException();
      }
   }

   public int hurtTime() {
      int var6 = 174889391;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1399115128) {
         return mc.thePlayer.hurtTime;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1399115128) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1250518093
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 553278441
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 198870011
         );

         throw new IOException();
      }
   }

   public int heldItemSlot() {
      int var7 = 2015310363;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1057386277) {
         return mc.thePlayer.inventory.currentItem;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1057386277) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1730890115
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 515266322
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 10624105
         );

         throw new IOException();
      }
   }

   public double ticksExisted() {
      int var7 = 1084424232;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 85459266) {
         return mc.thePlayer.ticksExisted;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 85459266) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 31295522
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 796193305
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1924612470
         );

         throw new RuntimeException();
      }
   }

   public double fallDistance() {
      int var7 = 790640318;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 2030155249) {
         return mc.thePlayer.fallDistance;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 507906603) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 15945946
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 2030155249
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1035603918
         );

         throw new IllegalAccessException();
      }
   }

   public double health() {
      int var7 = 2013526508;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1071657117) {
         return mc.thePlayer.getHealth();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -2141484007) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 982847914
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1071657117
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1966836787
         );

         throw new RuntimeException();
      }
   }

   public double maxHealth() {
      int var7 = 1481375261;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1033899798) {
         return mc.thePlayer.getMaxHealth();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1033899798) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 810321154
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -887522008
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 902710746
         );

         throw new IOException();
      }
   }

   public double armorValue() {
      int var7 = 430526765;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -850753176) {
         return mc.thePlayer.getTotalArmorValue();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -939992847) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1472293921
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -850753176
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 161400622
         );

         throw new RuntimeException();
      }
   }

   public double hunger() {
      int var8 = 807694315;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -2128380071) {
         return mc.thePlayer.getFoodStats().getFoodLevel();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -2128380071) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1677868405
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1910001479
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1959994094
         );

         throw new RuntimeException();
      }
   }

   public double absorption() {
      int var7 = 87451356;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 699610848) {
         return mc.thePlayer.getAbsorptionAmount();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 699610848) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1656455730
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1440984893
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 263229082
         );

         throw new IllegalAccessException();
      }
   }

   public double pitch() {
      int var7 = 1863451942;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 2022713651) {
         return mc.thePlayer.rotationPitch;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 2047618715) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1502932038
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 2022713651
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1265113733
         );

         throw new RuntimeException();
      }
   }

   public double yaw() {
      int var7 = 631099616;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 753829633) {
         return mc.thePlayer.rotationYaw;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 753829633) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1917995208
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1929597955
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1702193780
         );

         throw new IOException();
      }
   }

   public double x() {
      int var6 = 935783688;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1103665087) {
         return mc.thePlayer.posX;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -475186741) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1817730839
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1103665087
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 482793072
         );

         throw new IllegalAccessException();
      }
   }

   public double y() {
      int var6 = 1238987306;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1321963858) {
         return mc.thePlayer.posY;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1172834043) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 610444779
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1321963858
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1387637375
         );

         throw new IOException();
      }
   }

   public double z() {
      int var6 = 1672758031;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 497162363) {
         return mc.thePlayer.posZ;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 610735385) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1493514828
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 497162363
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 53295410
         );

         throw new IOException();
      }
   }

   public double prevX() {
      int var6 = 1973129929;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1394829749) {
         return mc.thePlayer.prevPosX;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -804408445) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1393659166
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1394829749
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1049660656
         );

         throw new IllegalAccessException();
      }
   }

   public double prevY() {
      int var6 = 634853934;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 783864177) {
         return mc.thePlayer.prevPosY;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 783864177) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 287772863
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -798391869
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1777943688
         );

         throw new IllegalAccessException();
      }
   }

   public double prevZ() {
      int var6 = 704933278;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1344498929) {
         return mc.thePlayer.prevPosZ;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 98603987) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 54268274
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1344498929
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1484438449
         );

         throw new IOException();
      }
   }

   public double motionX() {
      int var6 = 23537904;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 188303232) {
         return mc.thePlayer.motionX;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 188303232) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1769927051
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -923310576
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 63645576
         );

         throw new IOException();
      }
   }

   public double motionY() {
      int var6 = 1741606771;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1047952283) {
         return mc.thePlayer.motionY;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1047952283) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 531192881
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 577328962
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 470496994
         );

         throw new IOException();
      }
   }

   public double motionZ() {
      int var6 = 1998606737;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1191015285) {
         return mc.thePlayer.motionZ;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1191015285) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 667784269
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1339288235
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1049223052
         );

         throw new IllegalAccessException();
      }
   }

   public double speed() {
      int var5 = 1393592629;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1736160854) {
         return C287.getSpeed();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 662812144) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 682872307
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1736160854
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1549383593
         );

         throw new RuntimeException();
      }
   }

   public double timerSpeed() {
      int var7 = 248911171;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1991289368) {
         return mc.timer.timerSpeed;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1566644806) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1775421521
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1991289368
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 724609006
         );

         throw new IOException();
      }
   }

   public double getBaseMoveSpeed() {
      int var4 = 1545474328;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -521107262) {
         return C287.getBaseMoveSpeed();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1801725680) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 207089672
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -521107262
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1368429640
         );

         throw new IOException();
      }
   }

   public ItemStack getInventorySlot(int var1) {
      int var10 = 2030234842;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -937990445) {
         Container var5 = mc.thePlayer.inventoryContainer;
         return var5.getSlot(var1).getStack();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -937990445) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2042841533
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -338882941
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1879453858
         );

         throw new RuntimeException();
      }
   }

   public String getServerIP() {
      int var10;
      label126: {
         label125: {
            var10 = 393126550;
            label124:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1149954896) {
               var10 = 227560500;
               if (!mc.isSingleplayer()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1820484000) {
                     break label126;
                  }

                  var10 = 1368145466;
                  if (mc.getCurrentServerData() != null) {
                     label104:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                           case 234875164:
                              var10 = 1140282256;
                              break label104;
                           case 311957934:
                           default:
                              break label126;
                           case 358674715:
                              break label104;
                           case 1460651648:
                        }
                     }

                     String var7 = mc.getCurrentServerData().serverIP;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 532323458) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 532323458) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (1115071092 ^ var10));

                        int var13 = 1390700956 ^ var10;
                        throw new IOException("double");
                     }

                     int var10000 = 747491130 ^ var10;
                     return var7;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1939738158) {
                     break label125;
                  }

                  var10 = 1696266552;
               } else {
                  var10 = 1696266552;
               }

               String var20 = vikjbvxepa(m2318(), var10);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 685230531) {
                  break label125;
               }

               label121:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                     case 65284038:
                        var10 ^= 550087867;
                        break label121;
                     case 568499328:
                        break;
                     case 1421372676:
                     default:
                        break label124;
                     case 1603584950:
                        break label121;
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 122237054) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var11) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                     case -393948544:
                        var10 = 648700007 ^ var10;
                        break;
                     case 781888538:
                        var10 = m2320(var10, 2120855476);
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -573058631) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -573058631) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (841787369 ^ var10));

                     int var17 = 178505258 ^ var10;
                     throw new RuntimeException("double");
                  }

                  m2320(var10, 1421895325);
                  return var20;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2077549907) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (493196241 ^ var10)) {
                  int var15 = 917792036 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1149954896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (800862672 ^ var10)) {
                     var15 = 48482843 ^ var10;
                     throw new IOException();
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 685230531) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (2050258773 ^ var10)) {
               int var18 = 474586683 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1939738158 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1487482980 ^ var10)) {
                  var18 = 222351118 ^ var10;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1820484000) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (283068331 ^ var10));

      int var14 = 2095359651 ^ var10;
      throw new IllegalAccessException("double");
   }

   public void sendPacket(int var1, Object... var2) {
      int var331;
      label1348: {
         label1253: {
            label1252: {
               label1251: {
                  label1250: {
                     label1338: {
                        label1248: {
                           label1247: {
                              label1246: {
                                 label1339: {
                                    label1244: {
                                       label1243: {
                                          label1242: {
                                             label1241: {
                                                label1240: {
                                                   label1239: {
                                                      label1238: {
                                                         label1340: {
                                                            label1236: {
                                                               label1282: {
                                                                  var331 = 2048807361;
                                                                  label1136:
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -789410293) {
                                                                     var331 = 1228892583;
                                                                     Object var14 = null;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1241206074) {
                                                                        break label1282;
                                                                     }

                                                                     var331 = 266492118;
                                                                     label1232:
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var1 ^ var331)) {
                                                                        case 247890864:
                                                                           var331 = m2320(var331, 2087411818);
                                                                           byte var5 = (byte)(1938372796 ^ var331);
                                                                           int var126 = (Integer)var2[var5];
                                                                           C0DPacketCloseWindow var31 = new C0DPacketCloseWindow(var126);
                                                                           var14 = var31;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1672886813) {
                                                                              break label1238;
                                                                           }

                                                                           var331 = 2110080454 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1919151056) {
                                                                              break label1239;
                                                                           }

                                                                           var331 = 1609650016 ^ var331;

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 241090735) {
                                                                                 throw null;
                                                                              }

                                                                              throw new RuntimeException();
                                                                           } catch (RuntimeException var301) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -1914072878:
                                                                                    var331 = 35769295 ^ var331;
                                                                                    break;
                                                                                 case -1326872133:
                                                                                    var331 = 629262562 ^ var331;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IllegalAccessException("Error in hash");
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1662529878) {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1662529878) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (1257719384 ^ var331));

                                                                                 int var431 = 791544268 ^ var331;
                                                                                 throw new IllegalAccessException("double");
                                                                              }

                                                                              var331 = 1857347190 ^ var331;
                                                                              break;
                                                                           }
                                                                        case 247890867:
                                                                           var331 = 798512191;
                                                                           byte var184 = 0;
                                                                           float var166 = (Float)var2[var184];
                                                                           byte var212 = 1;
                                                                           float var188 = (Float)var2[var212];
                                                                           byte var238 = 2;
                                                                           boolean var216 = (Boolean)var2[var238];
                                                                           byte var258 = 3;
                                                                           boolean var242 = (Boolean)var2[var258];
                                                                           C0CPacketInput var89 = new C0CPacketInput(var166, var188, var216, var242);
                                                                           var14 = var89;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 2093130233) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 2093130233) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1509099828);

                                                                              throw new IOException("double");
                                                                           }

                                                                           var331 = 102556964;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 820455712) {
                                                                              break label1240;
                                                                           }

                                                                           label1174:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 17933836:
                                                                                    break label1174;
                                                                                 case 96145613:
                                                                                    var331 = 134016807;
                                                                                    break label1174;
                                                                                 case 1263729462:
                                                                                    break;
                                                                                 case 1635715032:
                                                                                 default:
                                                                                    break label1240;
                                                                              }
                                                                           }

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 125642696) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IOException();
                                                                           } catch (IOException var303) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -245990399:
                                                                                    var331 = 303488163 ^ var331;
                                                                                    break;
                                                                                 case 1072134456:
                                                                                    var331 = m2320(var331, 734067716);
                                                                                    break;
                                                                                 default:
                                                                                    throw new IOException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1642109209) {
                                                                              break label1348;
                                                                           }

                                                                           var331 = 286536832 ^ var331;
                                                                           break;
                                                                        case 247890868:
                                                                           var331 = m2320(var331, 215984595);
                                                                           Stream var77 = Arrays.stream(C0BPacketEntityAction.Action.values());
                                                                           Predicate var118 = var1x -> {
                                                                              int var12 = 54253346;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 434026768) {
                                                                                 label79: {
                                                                                    var12 = 770911807;
                                                                                    int var5x = var1x.getId();
                                                                                    byte var4 = 0;
                                                                                    int var9x = (Integer)var2[var4];
                                                                                    if (var5x == var9x) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1872327161) {
                                                                                          break label79;
                                                                                       }

                                                                                       var12 = 2097415414;
                                                                                       boolean var6 = true;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -400545869) {
                                                                                          break label79;
                                                                                       }

                                                                                       var12 = m2320(var12, 318555160);

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 150051381) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IOException();
                                                                                       } catch (IOException var13x) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                                                                                             case 1364362043:
                                                                                                var12 = 1095779343 ^ var12;
                                                                                                break;
                                                                                             case 2143684467:
                                                                                                var12 = 1149424774 ^ var12;
                                                                                                break;
                                                                                             default:
                                                                                                throw new RuntimeException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1540399937) {
                                                                                          m2320(var12, 894951395);
                                                                                          return var6;
                                                                                       }
                                                                                    } else {
                                                                                       var12 = 490146993;
                                                                                       boolean var22x = false;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -373791352) {
                                                                                          return var22x;
                                                                                       }
                                                                                    }

                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1540399937) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (746529536 ^ var12)) {
                                                                                          int var20x = 738692425 ^ var12;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -373791352
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (109182250 ^ var12)
                                                                                             )
                                                                                           {
                                                                                             var20x = 1939315325 ^ var12;
                                                                                             throw new RuntimeException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -400545869) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1388850644 ^ var12)) {
                                                                                       int var10000x = 2118111297 ^ var12;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1872327161
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (606081544 ^ var12)) {
                                                                                          var10000x = 1005564399 ^ var12;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1364362043
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12)
                                                                                                == (1742276845 ^ var12)) {
                                                                                             var10000x = 584796578 ^ var12;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 2143684467
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12)
                                                                                                   == (1021826344 ^ var12)) {
                                                                                                var10000x = 447420564 ^ var12;
                                                                                                throw new IllegalAccessException();
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              } else {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 434026768) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1549997465);

                                                                                 throw new RuntimeException("double");
                                                                              }
                                                                           };
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 435128360) {
                                                                              break label1241;
                                                                           }

                                                                           var331 = 813191969 ^ var331;
                                                                           Optional var79 = var77.filter(var118).findFirst();
                                                                           C0BPacketEntityAction.Action var15 = (C0BPacketEntityAction.Action)var79.orElse(null);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1708322527) {
                                                                              break label1242;
                                                                           }

                                                                           var331 = 912490297 ^ var331;
                                                                           EntityPlayerSP var153 = mc.thePlayer;
                                                                           C0BPacketEntityAction var82 = new C0BPacketEntityAction(var153, var15);
                                                                           var14 = var82;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 691464424) {
                                                                              break label1243;
                                                                           }

                                                                           var331 = 1740078445 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 344785795) {
                                                                              break label1136;
                                                                           }

                                                                           var331 = 1649837009 ^ var331;

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 12235169) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IllegalAccessException();
                                                                           } catch (IllegalAccessException var314) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case 104406280:
                                                                                    var331 = 1779789613 ^ var331;
                                                                                    break;
                                                                                 case 537305633:
                                                                                    var331 = 1322424520 ^ var331;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IOException("Error in hash");
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1452434531) {
                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 547252576) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1774231299 ^ var331)) {
                                                                                       int var395 = 1403874950 ^ var331;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 67233233
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (550108794 ^ var331)) {
                                                                                          var395 = 1310406055 ^ var331;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1452434531
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331)
                                                                                                == (943190519 ^ var331)) {
                                                                                             var395 = 668529677 ^ var331;
                                                                                             throw new IllegalAccessException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 251076253:
                                                                                    var331 ^= 1476029231;
                                                                                    break label1232;
                                                                                 case 468015239:
                                                                                 default:
                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 883916409) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (836869019 ^ var331)) {
                                                                                          int var393 = 1019259818 ^ var331;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 21654665
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331)
                                                                                                == (1439295206 ^ var331)) {
                                                                                             var393 = 861019852 ^ var331;
                                                                                             throw new IOException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 case 1458177514:
                                                                                    break label1232;
                                                                                 case 1663925780:
                                                                              }
                                                                           }
                                                                        case 247890870:
                                                                           var331 = 1222158914;
                                                                           C0APacketAnimation var29 = new C0APacketAnimation();
                                                                           var14 = var29;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1187336722) {
                                                                              break label1136;
                                                                           }

                                                                           var331 = 503680052;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -265526880) {
                                                                              break label1240;
                                                                           }

                                                                           var331 = m2320(var331, 948986875);

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 180528692) {
                                                                                 throw null;
                                                                              }

                                                                              throw new RuntimeException();
                                                                           } catch (RuntimeException var302) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -159075560:
                                                                                    var331 = 1037218793 ^ var331;
                                                                                    break;
                                                                                 case 883916409:
                                                                                    var331 = 93833797 ^ var331;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IOException("Error in hash");
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 403778641) {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 403778641) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (1081227594 ^ var331));

                                                                                 int var392 = 907541717 ^ var331;
                                                                                 throw new RuntimeException("double");
                                                                              }

                                                                              var331 = 506069545 ^ var331;
                                                                              break;
                                                                           }
                                                                        case 247890880:
                                                                           var331 = m2320(var331, 1623668584);
                                                                           byte var121 = (byte)(1864724411 ^ var331);
                                                                           Double var23 = (Double)var2[var121];
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 2032893427) {
                                                                              break label1240;
                                                                           }

                                                                           var331 = 42418271 ^ var331;
                                                                           byte var122 = (byte)(1839345639 ^ var331);
                                                                           Double var24 = (Double)var2[var122];
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1829863179) {
                                                                              break label1244;
                                                                           }

                                                                           var331 = 751511841 ^ var331;
                                                                           byte var123 = (byte)(1097402055 ^ var331);
                                                                           Double var25 = (Double)var2[var123];
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 189281794) {
                                                                              break label1240;
                                                                           }

                                                                           var331 = 44166501 ^ var331;
                                                                           C08PacketPlayerBlockPlacement var100 = new C08PacketPlayerBlockPlacement;
                                                                           byte var244 = (byte)(1137240997 ^ var331);
                                                                           double var225 = (Double)var2[var244];
                                                                           byte var272 = (byte)(1137240996 ^ var331);
                                                                           double var262 = (Double)var2[var272];
                                                                           byte var293 = (byte)(1137240999 ^ var331);
                                                                           double var284 = (Double)var2[var293];
                                                                           BlockPos var171 = new BlockPos(var225, var262, var284);
                                                                           byte var227 = (byte)(1137240998 ^ var331);
                                                                           int var197 = (Integer)var2[var227];
                                                                           byte var245 = (byte)(1137240993 ^ var331);
                                                                           ItemStack var230 = (ItemStack)var2[var245];
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 507993386) {
                                                                              break label1239;
                                                                           }

                                                                           var331 = 1090949859 ^ var331;
                                                                           float var247 = var23.floatValue();
                                                                           float var265 = var24.floatValue();
                                                                           float var274 = var25.floatValue();
                                                                           var100.<init>(var171, var197, var230, var247, var265, var274);
                                                                           var14 = var100;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 376687152) {
                                                                              break label1339;
                                                                           }

                                                                           var331 = 1869846991 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1844380747) {
                                                                              break label1282;
                                                                           }

                                                                           var331 = 1301589272 ^ var331;

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 240133729) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IllegalAccessException();
                                                                           } catch (IllegalAccessException var307) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -785133832:
                                                                                    var331 = m2320(var331, 1534338769);
                                                                                    break;
                                                                                 case 21654665:
                                                                                    var331 = 1635455647 ^ var331;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IOException("Error in hash");
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 177404018) {
                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 310336819) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (647988816 ^ var331)) {
                                                                                       int var385 = 478685144 ^ var331;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 177404018
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1540280033 ^ var331)
                                                                                          )
                                                                                        {
                                                                                          var385 = 1168355480 ^ var331;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 2131936944
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331)
                                                                                                == (185987782 ^ var331)) {
                                                                                             var385 = 274233214 ^ var331;
                                                                                             throw new IOException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 244308345:
                                                                                    var331 ^= 2088401069;
                                                                                    break label1232;
                                                                                 case 994606409:
                                                                                    break;
                                                                                 case 1256575342:
                                                                                    break label1232;
                                                                                 case 1266752219:
                                                                                 default:
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 542993522) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (1403588809 ^ var331));

                                                                                    int var384 = 608719390 ^ var331;
                                                                                    throw new RuntimeException("double");
                                                                              }
                                                                           }
                                                                        case 247890884:
                                                                           var331 = m2320(var331, 1586081111);
                                                                           byte var101 = (byte)(1366029698 ^ var331);
                                                                           Double var19 = (Double)var2[var101];
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1956664310) {
                                                                              break label1239;
                                                                           }

                                                                           var331 ^= 443375226;
                                                                           byte var102 = (byte)(1258728447 ^ var331);
                                                                           Double var20 = (Double)var2[var102];
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1479892954) {
                                                                              break label1282;
                                                                           }

                                                                           var331 = 1267639032 ^ var331;
                                                                           byte var172 = (byte)(8915203 ^ var331);
                                                                           double var130 = (Double)var2[var172];
                                                                           byte var7 = (byte)(8915202 ^ var331);
                                                                           double var200 = (Double)var2[var7];
                                                                           byte var9 = (byte)(8915201 ^ var331);
                                                                           double var250 = (Double)var2[var9];
                                                                           float var275 = var19.floatValue();
                                                                           float var286 = var20.floatValue();
                                                                           byte var13 = (byte)(8915206 ^ var331);
                                                                           boolean var296 = (Boolean)var2[var13];
                                                                           C03PacketPlayer.C06PacketPlayerPosLook var38 = new C03PacketPlayer.C06PacketPlayerPosLook(
                                                                              var130, var200, var250, var275, var286, var296
                                                                           );
                                                                           var14 = var38;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 71321624) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 71321624) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (1255658961 ^ var331));

                                                                              int var383 = 1796303567 ^ var331;
                                                                              throw new RuntimeException("double");
                                                                           }

                                                                           var331 = 35629017 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 347961040) {
                                                                              break label1246;
                                                                           }

                                                                           var331 = 1861836735 ^ var331;

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 35037149) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IOException();
                                                                           } catch (IOException var306) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case 1327792595:
                                                                                    var331 = m2320(var331, 1454521911);
                                                                                    break;
                                                                                 case 1668778795:
                                                                                    var331 = 1396203368 ^ var331;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IllegalAccessException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -88772503) {
                                                                              break label1240;
                                                                           }

                                                                           var331 = 41847214 ^ var331;
                                                                           break;
                                                                        case 247890886:
                                                                           label1144:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 145949418:
                                                                                 default:
                                                                                    break label1247;
                                                                                 case 247890940:
                                                                                    var331 = 1646752139;
                                                                                 case 650751813:
                                                                                    break label1144;
                                                                                 case 1743834418:
                                                                              }
                                                                           }

                                                                           byte var177 = (byte)(1646752139 ^ var331);
                                                                           int var141 = (Integer)var2[var177];
                                                                           C09PacketHeldItemChange var60 = new C09PacketHeldItemChange(var141);
                                                                           var14 = var60;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 289115227) {
                                                                              break label1242;
                                                                           }

                                                                           var331 = 849864414 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -2080064854) {
                                                                              break label1339;
                                                                           }

                                                                           var331 = 550439218 ^ var331;

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 161100456) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IllegalAccessException();
                                                                           } catch (IllegalAccessException var308) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -2105740485:
                                                                                    var331 = 802604639 ^ var331;
                                                                                    break;
                                                                                 case 547252576:
                                                                                    var331 = 1535808788 ^ var331;
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -53820990) {
                                                                              break label1241;
                                                                           }

                                                                           var331 = m2320(var331, 1655799707);
                                                                           break;
                                                                        case 247890888:
                                                                           var331 = m2320(var331, 1913951644);
                                                                           byte var178 = (byte)(2113326410 ^ var331);
                                                                           double var145 = (Double)var2[var178];
                                                                           byte var232 = (byte)(2113326411 ^ var331);
                                                                           double var209 = (Double)var2[var232];
                                                                           byte var266 = (byte)(2113326408 ^ var331);
                                                                           double var255 = (Double)var2[var266];
                                                                           byte var287 = (byte)(2113326409 ^ var331);
                                                                           boolean var279 = (Boolean)var2[var287];
                                                                           C03PacketPlayer.C04PacketPlayerPosition var61 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                              var145, var209, var255, var279
                                                                           );
                                                                           var14 = var61;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -273257901) {
                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1259781609) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1034429306 ^ var331)) {
                                                                                    int var372 = 200660069 ^ var331;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -273257901
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (820512891 ^ var331)) {
                                                                                       var372 = 414398016 ^ var331;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           var331 = 254950663 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1775795605) {
                                                                              break label1136;
                                                                           }

                                                                           var331 = 660330404 ^ var331;

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 98830540) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IOException();
                                                                           } catch (IOException var305) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -1686194701:
                                                                                    var331 = m2320(var331, 1845855521);
                                                                                    break;
                                                                                 case -1392951478:
                                                                                    var331 = 1224045686 ^ var331;
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -346907400) {
                                                                              break label1241;
                                                                           }

                                                                           var331 = m2320(var331, 541226044);
                                                                           break;
                                                                        case 247890890:
                                                                           label1167:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 247890940:
                                                                                    var331 = 292200964;
                                                                                    break label1167;
                                                                                 case 305862564:
                                                                                 default:
                                                                                    break label1246;
                                                                                 case 311871695:
                                                                                    break label1167;
                                                                                 case 665517420:
                                                                              }
                                                                           }

                                                                           Stream var63 = Arrays.stream(C07PacketPlayerDigging.Action.values());
                                                                           Predicate var112 = var1x -> {
                                                                              int var12;
                                                                              label94: {
                                                                                 var12 = 1392465201;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1745180278) {
                                                                                    var12 = 9441198;
                                                                                    int var5x = var1x.getId();
                                                                                    byte var4 = 0;
                                                                                    int var9x = (Integer)var2[var4];
                                                                                    if (var5x == var9x) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 75529584) {
                                                                                          var12 = 658740097;
                                                                                          byte var23x = 1;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 974953481) {
                                                                                             var12 = m2320(var12, 1613578941);

                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 174518794) {
                                                                                                   throw null;
                                                                                                }

                                                                                                throw new RuntimeException();
                                                                                             } catch (RuntimeException var13x) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                                                                                                   case 55765843:
                                                                                                      var12 = m2320(var12, 866172806);
                                                                                                      break;
                                                                                                   case 997624290:
                                                                                                      var12 = m2320(var12, 346305488);
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new RuntimeException("Error in hash");
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1638459550) {
                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var12)
                                                                                                            != -1734907872
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12)
                                                                                                         == (1033345785 ^ var12)) {
                                                                                                         int var20x = 1821255515 ^ var12;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12)
                                                                                                               == 55765843
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12)
                                                                                                               == (1670860049 ^ var12)) {
                                                                                                            var20x = 1612677013 ^ var12;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12)
                                                                                                                  == -1638459550
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12)
                                                                                                                  == (674320962 ^ var12)) {
                                                                                                               var20x = 1365154838 ^ var12;
                                                                                                               throw new IllegalAccessException("double");
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                m2320(var12, 1087901672);
                                                                                                return (boolean)var23x;
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                       break label94;
                                                                                    }

                                                                                    label90:
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                                                                                          case 8850979:
                                                                                             var12 = 1783036825;
                                                                                             break label90;
                                                                                          case 510561748:
                                                                                          default:
                                                                                             break label94;
                                                                                          case 546367584:
                                                                                             break label90;
                                                                                          case 1229784563:
                                                                                       }
                                                                                    }

                                                                                    byte var6 = (byte)(1783036825 ^ var12);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1379392715) {
                                                                                       int var17x = 2035553949 ^ var12;
                                                                                       return (boolean)var6;
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1379392715) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (768705212 ^ var12)) {
                                                                                       int var10000x = 1503916870 ^ var12;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1745180278
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (2005557524 ^ var12)) {
                                                                                          var10000x = 2048076265 ^ var12;
                                                                                          throw new IllegalAccessException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 974953481) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1292857464 ^ var12)) {
                                                                                    int var18x = 345431149 ^ var12;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 75529584
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1324735946 ^ var12)) {
                                                                                       var18x = 1557362037 ^ var12;
                                                                                       throw new IllegalAccessException();
                                                                                    }
                                                                                 }
                                                                              }
                                                                           };
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1957359584) {
                                                                              break label1239;
                                                                           }

                                                                           var331 = 905096894 ^ var331;
                                                                           Optional var65 = var63.filter(var112).findFirst();
                                                                           C07PacketPlayerDigging.Action var21 = (C07PacketPlayerDigging.Action)var65.orElse(
                                                                              null
                                                                           );
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 616588753) {
                                                                              break label1240;
                                                                           }

                                                                           var331 ^= 1121905571;
                                                                           Stream var69 = Arrays.stream(EnumFacing.values());
                                                                           Predicate var115 = var1x -> {
                                                                              int var12;
                                                                              label99: {
                                                                                 var12 = 58731490;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 469851920) {
                                                                                    var12 = 1969162636;
                                                                                    int var5x = var1x.getIndex();
                                                                                    byte var4 = 4;
                                                                                    int var9x = (Integer)var2[var4];
                                                                                    if (var5x != var9x) {
                                                                                       var12 = m2320(var12, 1622037170);
                                                                                       byte var23x = (byte)(368139070 ^ var12);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1349854736) {
                                                                                          int var22x = 108588514 ^ var12;
                                                                                          return (boolean)var23x;
                                                                                       }
                                                                                       break label99;
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1426568093) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1426568093) {
                                                                                          }
                                                                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 744902400);

                                                                                       throw new IllegalAccessException("double");
                                                                                    }

                                                                                    var12 = 109111047;
                                                                                    byte var6 = 1;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 872888376) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 872888376) {
                                                                                          }
                                                                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 223348763);

                                                                                       throw new IllegalAccessException("double");
                                                                                    }

                                                                                    var12 = 1212725689;

                                                                                    try {
                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 202157982) {
                                                                                          throw null;
                                                                                       }

                                                                                       throw new RuntimeException();
                                                                                    } catch (RuntimeException var13x) {
                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                                                                                          case -299921664:
                                                                                             var12 = 892335006;
                                                                                             break;
                                                                                          case 1111870922:
                                                                                             var12 = m2320(var12, 686555774);
                                                                                             break;
                                                                                          default:
                                                                                             throw new IllegalAccessException("Error in hash");
                                                                                       }
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 86367803) {
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                                                                                             case 188697461:
                                                                                                int var18x = 1932332315 ^ var12;
                                                                                                return (boolean)var6;
                                                                                             case 424976161:
                                                                                                return (boolean)var6;
                                                                                             case 1367079916:
                                                                                             default:
                                                                                                break label99;
                                                                                             case 1754950104:
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 86367803) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1384356493 ^ var12)) {
                                                                                       int var10000x = 603947675 ^ var12;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 469851920
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (629089010 ^ var12)) {
                                                                                          var10000x = 1654165149 ^ var12;
                                                                                          throw new RuntimeException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -299921664) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1353045698 ^ var12)) {
                                                                                    int var19x = 2130342915 ^ var12;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1111870922
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1898408586 ^ var12)) {
                                                                                       var19x = 1531424971 ^ var12;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1349854736
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (320902710 ^ var12)) {
                                                                                          var19x = 377949414 ^ var12;
                                                                                          throw new IllegalAccessException();
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           };
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 842479819) {
                                                                              break label1240;
                                                                           }

                                                                           var331 = 621959578 ^ var331;
                                                                           Optional var71 = var69.filter(var115).findFirst();
                                                                           EnumFacing var22 = (EnumFacing)var71.orElse(null);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 447083546) {
                                                                              break label1236;
                                                                           }

                                                                           var331 = 1302537972 ^ var331;
                                                                           byte var257 = (byte)(251107446 ^ var331);
                                                                           double var236 = (Double)var2[var257];
                                                                           byte var280 = (byte)(251107445 ^ var331);
                                                                           double var270 = (Double)var2[var280];
                                                                           byte var297 = (byte)(251107444 ^ var331);
                                                                           double var291 = (Double)var2[var297];
                                                                           BlockPos var179 = new BlockPos(var236, var270, var291);
                                                                           C07PacketPlayerDigging var74 = new C07PacketPlayerDigging(var21, var179, var22);
                                                                           var14 = var74;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 2008859576) {
                                                                              break label1243;
                                                                           }

                                                                           var331 = 1812170064 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 396421435) {
                                                                              break label1242;
                                                                           }

                                                                           label1159:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 263756431:
                                                                                    var331 ^= 654291113;
                                                                                 case 1722024418:
                                                                                    break label1159;
                                                                                 case 1864707328:
                                                                                 default:
                                                                                    break label1248;
                                                                                 case 1868779336:
                                                                              }
                                                                           }

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 64414792) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IllegalAccessException();
                                                                           } catch (IllegalAccessException var312) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case 534536528:
                                                                                    var331 = 819598629 ^ var331;
                                                                                    break;
                                                                                 case 542993522:
                                                                                    var331 = 1999254657 ^ var331;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IOException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1727215495) {
                                                                              break label1253;
                                                                           }

                                                                           var331 = m2320(var331, 235519660);
                                                                           break;
                                                                        case 247890892:
                                                                           var331 = m2320(var331, 1907363396);
                                                                           Stream var54 = Arrays.stream(C02PacketUseEntity.Action.values());
                                                                           Predicate var109 = var1x -> {
                                                                              int var12;
                                                                              label123: {
                                                                                 var12 = 734844445;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1583788265) {
                                                                                    var12 = 1443254493;
                                                                                    int var5x = var1x.getId();
                                                                                    byte var4 = 1;
                                                                                    int var9x = (Integer)var2[var4];
                                                                                    if (var5x != var9x) {
                                                                                       label99:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                                                                                             case 111962794:
                                                                                                var12 = 51532896;
                                                                                                break label99;
                                                                                             case 356277904:
                                                                                                break;
                                                                                             case 911919177:
                                                                                                break label99;
                                                                                             case 1344802047:
                                                                                             default:
                                                                                                break label123;
                                                                                          }
                                                                                       }

                                                                                       byte var23x = (byte)(51532896 ^ var12);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 412263168) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 412263168) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != (718076626 ^ var12)
                                                                                          );

                                                                                          int var22x = 658159985 ^ var12;
                                                                                          throw new RuntimeException("double");
                                                                                       }

                                                                                       int var21x = 1836612663 ^ var12;
                                                                                       return (boolean)var23x;
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1338865942) {
                                                                                       break label123;
                                                                                    }

                                                                                    var12 = 503753905;
                                                                                    byte var6 = 1;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -264936056) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -264936056) {
                                                                                          }
                                                                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 969220037);

                                                                                       throw new RuntimeException("double");
                                                                                    }

                                                                                    var12 = m2320(var12, 381816814);

                                                                                    try {
                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 16577612) {
                                                                                          throw null;
                                                                                       }

                                                                                       throw new RuntimeException();
                                                                                    } catch (RuntimeException var13x) {
                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                                                                                          case 1176836856:
                                                                                             var12 = 1440382650 ^ var12;
                                                                                             break;
                                                                                          case 2003053777:
                                                                                             var12 = 1945262207 ^ var12;
                                                                                             break;
                                                                                          default:
                                                                                             throw new IllegalAccessException("Error in hash");
                                                                                       }
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -386470102) {
                                                                                       break label123;
                                                                                    }

                                                                                    label113:
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                                                                                          case 74158325:
                                                                                             int var17x = 863303090 ^ var12;
                                                                                             return (boolean)var6;
                                                                                          case 170171954:
                                                                                             return (boolean)var6;
                                                                                          case 970532107:
                                                                                          default:
                                                                                             break label113;
                                                                                          case 1835679122:
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1583788265) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (743606473 ^ var12)) {
                                                                                       int var10000x = 203428604 ^ var12;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1934705339
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1582553448 ^ var12)) {
                                                                                          var10000x = 272464758 ^ var12;
                                                                                          throw new RuntimeException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -386470102) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1334931924 ^ var12)) {
                                                                                    int var18x = 446565525 ^ var12;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1176836856
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (74936506 ^ var12)) {
                                                                                       var18x = 1189082410 ^ var12;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1338865942
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (413396858 ^ var12)) {
                                                                                          var18x = 97862914 ^ var12;
                                                                                          throw new RuntimeException();
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           };
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -225266541) {
                                                                              break label1246;
                                                                           }

                                                                           var331 = 683230811 ^ var331;
                                                                           Optional var56 = var54.filter(var109).findFirst();
                                                                           C02PacketUseEntity.Action var16 = (C02PacketUseEntity.Action)var56.orElse(null);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1218935222) {
                                                                              break label1338;
                                                                           }

                                                                           var331 = 1491512680 ^ var331;
                                                                           byte var175 = (byte)(235781537 ^ var331);
                                                                           Entity var137 = (Entity)var2[var175];
                                                                           C02PacketUseEntity var59 = new C02PacketUseEntity(var137, var16);
                                                                           var14 = var59;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1886252296) {
                                                                              break label1250;
                                                                           }

                                                                           var331 = 760629854 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 450871289) {
                                                                              break label1246;
                                                                           }

                                                                           label1151:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 75633445:
                                                                                    var331 ^= 310731059;
                                                                                    break label1151;
                                                                                 case 1055630802:
                                                                                 default:
                                                                                    break label1242;
                                                                                 case 1266255744:
                                                                                    break label1151;
                                                                                 case 1567880651:
                                                                              }
                                                                           }

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 10450421) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IOException();
                                                                           } catch (IOException var310) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -1896565151:
                                                                                    var331 = m2320(var331, 1626119467);
                                                                                    break;
                                                                                 case 310336819:
                                                                                    var331 = 863887425 ^ var331;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IOException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1987027142) {
                                                                              break label1338;
                                                                           }

                                                                           var331 = 1813654596 ^ var331;
                                                                           break;
                                                                        case 247890894:
                                                                           label1209:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 247890940:
                                                                                    var331 = 1349416504;
                                                                                    break label1209;
                                                                                 case 300594286:
                                                                                    break;
                                                                                 case 436734035:
                                                                                    break label1209;
                                                                                 case 1857006934:
                                                                                 default:
                                                                                    break label1244;
                                                                              }
                                                                           }

                                                                           byte var106 = (byte)(1349416504 ^ var331);
                                                                           Double var17 = (Double)var2[var106];
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -2089569854) {
                                                                              break label1251;
                                                                           }

                                                                           var331 ^= 570555258;
                                                                           byte var107 = (byte)(1919913283 ^ var331);
                                                                           Double var18 = (Double)var2[var107];
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1820562925) {
                                                                              break label1246;
                                                                           }

                                                                           var331 = 204522607 ^ var331;
                                                                           float var134 = var17.floatValue();
                                                                           float var174 = var18.floatValue();
                                                                           byte var231 = (byte)(2120173871 ^ var331);
                                                                           boolean var205 = (Boolean)var2[var231];
                                                                           C03PacketPlayer.C05PacketPlayerLook var52 = new C03PacketPlayer.C05PacketPlayerLook(
                                                                              var134, var174, var205
                                                                           );
                                                                           var14 = var52;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -218478229) {
                                                                              break label1240;
                                                                           }

                                                                           var331 = 270743512 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1944319915) {
                                                                              break label1247;
                                                                           }

                                                                           var331 = m2320(var331, 1325154895);

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 251155752) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IOException();
                                                                           } catch (IOException var315) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case 67233233:
                                                                                    var331 = m2320(var331, 1690506327);
                                                                                    break;
                                                                                 case 1259781609:
                                                                                    var331 = 1830944592 ^ var331;
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 572082026) {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 572082026) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (1119372962 ^ var331));

                                                                                 int var360 = 1361685714 ^ var331;
                                                                                 throw new IOException("double");
                                                                              }
                                                                           }

                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 71457544:
                                                                                    var331 ^= 2037059406;
                                                                                    break label1232;
                                                                                 case 1203419993:
                                                                                 default:
                                                                                    break label1340;
                                                                                 case 2042431849:
                                                                                    break label1232;
                                                                                 case 2076346686:
                                                                              }
                                                                           }
                                                                        case 247890898:
                                                                           var331 = 568914451;
                                                                           byte var182 = 0;
                                                                           boolean var157 = (Boolean)var2[var182];
                                                                           C03PacketPlayer var83 = new C03PacketPlayer(var157);
                                                                           var14 = var83;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 256348313) {
                                                                              break label1248;
                                                                           }

                                                                           var331 = 1330873249;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 2057051402) {
                                                                              break label1252;
                                                                           }

                                                                           var331 = 909793098;

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 152125221) {
                                                                                 throw null;
                                                                              }

                                                                              throw new RuntimeException();
                                                                           } catch (RuntimeException var311) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -1311589807:
                                                                                    var331 = 630459055;
                                                                                    break;
                                                                                 case 1515236225:
                                                                                    var331 = 954484885;
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 748705145) {
                                                                              break label1348;
                                                                           }

                                                                           var331 = m2320(var331, 414985484);
                                                                           break;
                                                                        case 247890925:
                                                                           var331 = m2320(var331, 1218698148);
                                                                           byte var183 = (byte)(1195475826 ^ var331);
                                                                           UUID var160 = (UUID)var2[var183];
                                                                           C18PacketSpectate var84 = new C18PacketSpectate(var160);
                                                                           var14 = var84;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 973872018) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 973872018) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (1466521715 ^ var331));

                                                                              int var354 = 876592844 ^ var331;
                                                                              throw new RuntimeException("double");
                                                                           }

                                                                           var331 = 2053743825 ^ var331;
                                                                           break;
                                                                        case 247890929:
                                                                           var331 = m2320(var331, 1665846026);
                                                                           byte var180 = (byte)(1822987228 ^ var331);
                                                                           int var151 = (Integer)var2[var180];
                                                                           C00PacketKeepAlive var75 = new C00PacketKeepAlive(var151);
                                                                           var14 = var75;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1698995939) {
                                                                              break label1252;
                                                                           }

                                                                           var331 = 248180244 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 320073283) {
                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 320073283) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (922406686 ^ var331)) {
                                                                                    int var352 = 839775737 ^ var331;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1958534248
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (390252748 ^ var331)) {
                                                                                       var352 = 1492669668 ^ var331;
                                                                                       throw new RuntimeException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           var331 = 1851891895 ^ var331;

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 122122533) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IllegalAccessException();
                                                                           } catch (IllegalAccessException var313) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -767854149:
                                                                                    var331 = 953450666 ^ var331;
                                                                                    break;
                                                                                 case 1612639224:
                                                                                    var331 = m2320(var331, 1318073058);
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 345996522) {
                                                                              break label1246;
                                                                           }

                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 16704211:
                                                                                    var331 ^= 2143012926;
                                                                                 case 613992641:
                                                                                    break label1232;
                                                                                 case 1000929113:
                                                                                    break;
                                                                                 case 1798119593:
                                                                                 default:
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -159075560) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (873973114 ^ var331));

                                                                                    int var351 = 922458460 ^ var331;
                                                                                    throw new IllegalAccessException("double");
                                                                              }
                                                                           }
                                                                        case 247890938:
                                                                           var331 = 821465639;
                                                                           byte var189 = 0;
                                                                           int var170 = (Integer)var2[var189];
                                                                           byte var217 = 1;
                                                                           short var193 = (Short)var2[var217];
                                                                           byte var243 = 2;
                                                                           boolean var221 = (Boolean)var2[var243];
                                                                           C0FPacketConfirmTransaction var90 = new C0FPacketConfirmTransaction(
                                                                              var170, var193, var221
                                                                           );
                                                                           var14 = var90;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -2018209479) {
                                                                              break label1250;
                                                                           }

                                                                           var331 = 671323793;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1075623049) {
                                                                              break label1136;
                                                                           }

                                                                           var331 = 544292784;

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 249252628) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IOException();
                                                                           } catch (IOException var304) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case 59374977:
                                                                                    var331 = m2320(var331, 7625784);
                                                                                    break;
                                                                                 case 1958534248:
                                                                                    var331 = 249808821;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IllegalAccessException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 2825281) {
                                                                              break label1251;
                                                                           }

                                                                           var331 = m2320(var331, 489505835);
                                                                           break;
                                                                        case 247890966:
                                                                           var331 = m2320(var331, 1676343570);
                                                                           Stream var40 = Arrays.stream(C16PacketClientStatus.EnumState.values());
                                                                           Predicate var104 = var1x -> {
                                                                              int var12 = 1852514375;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1935213115) {
                                                                                 var12 = 1977971531;
                                                                                 int var5x = var1x.getId();
                                                                                 byte var4 = 0;
                                                                                 int var9x = (Integer)var2[var4];
                                                                                 if (var5x != var9x) {
                                                                                    var12 = 1215581224;
                                                                                    boolean var20x = false;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1134715202) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1134715202) {
                                                                                          }
                                                                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 557789433);

                                                                                       throw new RuntimeException("double");
                                                                                    } else {
                                                                                       return var20x;
                                                                                    }
                                                                                 } else {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1356096933) {
                                                                                       var12 = 1802046772;
                                                                                       boolean var6 = true;
                                                                                       label82:
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1531472291) {
                                                                                          label90:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                                                                                                case 1827581:
                                                                                                   var12 = 1140781849;
                                                                                                case 58769355:
                                                                                                   break label90;
                                                                                                case 1463087745:
                                                                                                default:
                                                                                                   break label82;
                                                                                                case 1469173450:
                                                                                             }
                                                                                          }

                                                                                          try {
                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 62764286) {
                                                                                                throw null;
                                                                                             }

                                                                                             throw new IOException();
                                                                                          } catch (IOException var13x) {
                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                                                                                                case -547691519:
                                                                                                   var12 = 1522209798 ^ var12;
                                                                                                   break;
                                                                                                case 536320202:
                                                                                                   var12 = m2320(var12, 581876639);
                                                                                                   break;
                                                                                                default:
                                                                                                   throw new IllegalAccessException("Error in hash");
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 176309299) {
                                                                                                do {
                                                                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 176309299) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var12)
                                                                                                      != (938375139 ^ var12)
                                                                                                );

                                                                                                int var19x = 1572493235 ^ var12;
                                                                                                throw new RuntimeException("double");
                                                                                             }

                                                                                             m2320(var12, 1197601361);
                                                                                             return var6;
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 536320202) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1865275998 ^ var12)) {
                                                                                          int var10000x = 980498489 ^ var12;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1356096933
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (62334374 ^ var12)) {
                                                                                             var10000x = 1422619709 ^ var12;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1531472291
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12)
                                                                                                   == (133431354 ^ var12)) {
                                                                                                var10000x = 1201388876 ^ var12;
                                                                                                throw new IllegalAccessException();
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              } else {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 831379129) {
                                                                                    }
                                                                                 } while (
                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 49780486
                                                                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1935213115
                                                                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 125664793
                                                                                 );

                                                                                 throw new IOException("double");
                                                                              }
                                                                           };
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1615138339) {
                                                                              break label1253;
                                                                           }

                                                                           var331 = 524692265 ^ var331;
                                                                           Optional var42 = var40.filter(var104).findFirst();
                                                                           C16PacketClientStatus.EnumState var27 = (C16PacketClientStatus.EnumState)var42.orElse(
                                                                              null
                                                                           );
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1703651477) {
                                                                              break label1247;
                                                                           }

                                                                           var331 = 1246104679 ^ var331;
                                                                           C16PacketClientStatus var45 = new C16PacketClientStatus(var27);
                                                                           var14 = var45;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -935054255) {
                                                                              break label1240;
                                                                           }

                                                                           var331 = 1191029708 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -5674445) {
                                                                              break label1282;
                                                                           }

                                                                           var331 = m2320(var331, 1937922429);

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 136805701) {
                                                                                 throw null;
                                                                              }

                                                                              throw new RuntimeException();
                                                                           } catch (RuntimeException var309) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -1148957239:
                                                                                    var331 = 720780299 ^ var331;
                                                                                    break;
                                                                                 case 1673241048:
                                                                                    var331 = m2320(var331, 301056393);
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -332026480) {
                                                                              break label1242;
                                                                           }

                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 154475918:
                                                                                    var331 ^= 548311569;
                                                                                 case 411488475:
                                                                                    break label1232;
                                                                                 case 1191573724:
                                                                                    break;
                                                                                 case 1418657350:
                                                                                 default:
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 537305633) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (1580967101 ^ var331));

                                                                                    int var350 = 2049630503 ^ var331;
                                                                                    throw new RuntimeException("double");
                                                                              }
                                                                           }
                                                                        case 247890975:
                                                                           var331 = m2320(var331, 414568467);
                                                                           byte var120 = (byte)(391612613 ^ var331);
                                                                           C94 var26 = (C94)var2[var120];
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1162066392) {
                                                                              break label1238;
                                                                           }

                                                                           var331 = 1557013396 ^ var331;
                                                                           PlayerCapabilities var162 = var26.getActualAbilites();
                                                                           C13PacketPlayerAbilities var88 = new C13PacketPlayerAbilities(var162);
                                                                           var14 = var88;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1556961930) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1556961930) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (1906282091 ^ var331));

                                                                              int var349 = 909584455 ^ var331;
                                                                              throw new IllegalAccessException("double");
                                                                           }

                                                                           var331 = 410411085 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1619109662) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1619109662) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (1550265971 ^ var331));

                                                                              int var10000 = 153855188 ^ var331;
                                                                              throw new IOException("double");
                                                                           }

                                                                           var331 = 1235313798 ^ var331;

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331) != 49835636) {
                                                                                 throw null;
                                                                              }

                                                                              throw new RuntimeException();
                                                                           } catch (RuntimeException var316) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var331)) {
                                                                                 case -764052272:
                                                                                    var331 = 2045966085 ^ var331;
                                                                                    break;
                                                                                 case 208790296:
                                                                                    var331 = m2320(var331, 1647469820);
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 501400827) {
                                                                              break label1282;
                                                                           }

                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 20744200:
                                                                                    var331 ^= 1586790204;
                                                                                    break label1232;
                                                                                 case 492212495:
                                                                                    break;
                                                                                 case 727187707:
                                                                                    break label1232;
                                                                                 case 1801215501:
                                                                                 default:
                                                                                    break label1136;
                                                                              }
                                                                           }
                                                                        default:
                                                                           label1182:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var331)) {
                                                                                 case 247890940:
                                                                                    var331 = 1026041763;
                                                                                    break label1182;
                                                                                 case 1665050479:
                                                                                    break;
                                                                                 case 1783501807:
                                                                                    break label1182;
                                                                                 case 2018373607:
                                                                                 default:
                                                                                    break label1236;
                                                                              }
                                                                           }
                                                                     }

                                                                     C73.sendPacketNoEvent((Packet<?>)var14);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -381600487) {
                                                                        int var430 = 1531477687 ^ var331;
                                                                        return;
                                                                     }
                                                                     break label1340;
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1075623049) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1324696657 ^ var331)) {
                                                                        int var398 = 834448046 ^ var331;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -1775795605
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (33380719 ^ var331)) {
                                                                           var398 = 1671846971 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -789410293
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (686995840 ^ var331)) {
                                                                              var398 = 1711647190 ^ var331;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1187336722
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (722693454 ^ var331)) {
                                                                                 var398 = 146136350 ^ var331;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 344785795
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1011050026 ^ var331)) {
                                                                                    var398 = 436311688 ^ var331;
                                                                                    throw new RuntimeException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1844380747) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1067109235 ^ var331)) {
                                                                     int var438 = 911038065 ^ var331;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 501400827
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (446835172 ^ var331)) {
                                                                        var438 = 1909852182 ^ var331;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 534536528
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1725486202 ^ var331)) {
                                                                           var438 = 1377253524 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1479892954
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (362901770 ^ var331)) {
                                                                              var438 = 455111759 ^ var331;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -5674445
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1165549552 ^ var331)) {
                                                                                 var438 = 947892335 ^ var331;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1241206074
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1801206536 ^ var331)) {
                                                                                    var438 = 370549421 ^ var331;
                                                                                    throw new RuntimeException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 447083546) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (86947148 ^ var331));

                                                            int var371 = 1677293563 ^ var331;
                                                            throw new IOException("double");
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -381600487) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1478091749 ^ var331)) {
                                                               int var428 = 2095379130 ^ var331;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1668778795
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (425352631 ^ var331)) {
                                                                  var428 = 1783197180 ^ var331;
                                                                  throw new RuntimeException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1672886813) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1427206853 ^ var331)) {
                                                            int var436 = 1868034102 ^ var331;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -1162066392
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1619347626 ^ var331)) {
                                                               var436 = 1393020483 ^ var331;
                                                               throw new IllegalAccessException("double");
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1956664310) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (600394655 ^ var331)) {
                                                         int var432 = 190519094 ^ var331;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1919151056
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1881355473 ^ var331)) {
                                                            var432 = 910542660 ^ var331;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 507993386
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1908379035 ^ var331)) {
                                                               var432 = 1945517474 ^ var331;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -1957359584
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (880749355 ^ var331)) {
                                                                  var432 = 2070858616 ^ var331;
                                                                  throw new IllegalAccessException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 820455712) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1191470807 ^ var331)) {
                                                      int var417 = 1869816097 ^ var331;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 2032893427
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1489228203 ^ var331)) {
                                                         var417 = 1091500787 ^ var331;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -935054255
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (872386844 ^ var331)) {
                                                            var417 = 1034657796 ^ var331;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -265526880
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (150098498 ^ var331)) {
                                                               var417 = 1532541971 ^ var331;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 842479819
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1231924094 ^ var331)) {
                                                                  var417 = 1829502780 ^ var331;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 59374977
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1004848501 ^ var331)) {
                                                                     var417 = 507706441 ^ var331;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 616588753
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1108384686 ^ var331)) {
                                                                        var417 = 1260668780 ^ var331;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -1914072878
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (707114028 ^ var331)) {
                                                                           var417 = 1313156980 ^ var331;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 189281794
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (640603480 ^ var331)) {
                                                                              var417 = 1235497824 ^ var331;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -218478229
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1375046188 ^ var331)) {
                                                                                 var417 = 1624726237 ^ var331;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -88772503
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (698398361 ^ var331)) {
                                                                                    var417 = 687856694 ^ var331;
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
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1072134456) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (673211665 ^ var331)) {
                                                   int var409 = 516444718 ^ var331;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -346907400
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (472603709 ^ var331)) {
                                                      var409 = 1819219352 ^ var331;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1327792595
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (364582822 ^ var331)) {
                                                         var409 = 805613389 ^ var331;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -245990399
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (91835807 ^ var331)) {
                                                            var409 = 1333288170 ^ var331;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 435128360
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1097591566 ^ var331)) {
                                                               var409 = 679919075 ^ var331;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -53820990
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (293189405 ^ var331)) {
                                                                  var409 = 995811245 ^ var331;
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
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 396421435) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1838114741 ^ var331)) {
                                                int var405 = 1328882607 ^ var331;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 289115227
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (206299129 ^ var331)) {
                                                   var405 = 1642344995 ^ var331;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -1708322527
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (12631009 ^ var331)) {
                                                      var405 = 1570743312 ^ var331;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -332026480
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1924324886 ^ var331)) {
                                                         var405 = 621668634 ^ var331;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 2008859576) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (52552205 ^ var331)) {
                                             int var403 = 1047657307 ^ var331;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 691464424
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1849076932 ^ var331)) {
                                                var403 = 1814893559 ^ var331;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1829863179) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (1714393304 ^ var331));

                                    int var391 = 1000021499 ^ var331;
                                    throw new IllegalAccessException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1148957239) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1764965595 ^ var331)) {
                                       int var388 = 1346980589 ^ var331;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 376687152
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1914362006 ^ var331)) {
                                          var388 = 454790660 ^ var331;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -2080064854
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1304059438 ^ var331)) {
                                             var388 = 1858288044 ^ var331;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 450871289) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (911574703 ^ var331)) {
                                    int var376 = 1255752529 ^ var331;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -1820562925
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1933067341 ^ var331)) {
                                       var376 = 60458707 ^ var331;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 347961040
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (41496190 ^ var331)) {
                                          var376 = 42640910 ^ var331;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -225266541
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (109290231 ^ var331)) {
                                             var376 = 973416399 ^ var331;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 345996522
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1838004005 ^ var331)) {
                                                var376 = 588258292 ^ var331;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -764052272
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1423043771 ^ var331)) {
                                                   var376 = 1235822180 ^ var331;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 208790296
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1436254850 ^ var331)) {
                                                      var376 = 417546168 ^ var331;
                                                      throw new RuntimeException("double");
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
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1703651477) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (42115753 ^ var331)) {
                                 int var374 = 1078326762 ^ var331;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1944319915
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (21598202 ^ var331)) {
                                    var374 = 464508460 ^ var331;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 256348313) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != (789867085 ^ var331));

                        int var368 = 1274850248 ^ var331;
                        throw new IOException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1987027142) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (358521490 ^ var331)) {
                           int var366 = 1498589051 ^ var331;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -1218935222 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1949431967 ^ var331)) {
                              var366 = 1333599957 ^ var331;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1886252296) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (744159049 ^ var331)) {
                        int var364 = 1459904465 ^ var331;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -2018209479 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1319689272 ^ var331)) {
                           var364 = 264383750 ^ var331;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 2825281) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (500907978 ^ var331)) {
                     int var361 = 422688598 ^ var331;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -2105740485 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (2135107736 ^ var331)) {
                        var361 = 1143686863 ^ var331;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -2089569854 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (722948269 ^ var331)) {
                           var361 = 899693836 ^ var331;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != -1686194701) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1160643475 ^ var331)) {
                  int var355 = 122083552 ^ var331;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1698995939 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (454821516 ^ var331)) {
                     var355 = 1728668267 ^ var331;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -1392951478 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (2141968567 ^ var331)) {
                        var355 = 1629890348 ^ var331;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 1515236225 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (299061198 ^ var331)) {
                           var355 = 355833965 ^ var331;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 2057051402 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (848319706 ^ var331)) {
                              var355 = 69238723 ^ var331;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1615138339) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (903394112 ^ var331)) {
               int var369 = 2124609927 ^ var331;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == -1727215495 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (80336917 ^ var331)) {
                  var369 = 2076967062 ^ var331;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) != 1642109209) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1683871320 ^ var331)) {
            int var415 = 1632504931 ^ var331;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == 748705145 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var331) == (1511776444 ^ var331)) {
               var415 = 1946875573 ^ var331;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static {
      f2297[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2297[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2297[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f2297[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f2297[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f2297[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f2297[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f2297[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2297[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2297[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2297[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f2297[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f2297[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f2297[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2297[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(6693710099131625651L).nextInt();
      f2294 = 869416830 ^ var3;
   }

   public static String vikjbvxepa(byte[] var0, int var1) {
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
      String var29 = f2296;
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

   private static byte[] m2318() {
      return new byte[]{0, 0, 0, 12, 0, 0, 0, 0};
   }

   private static byte[] m2319() {
      return new byte[]{49, 69, 57, 95, 50, 88, 54, 82, 53, 94, 49, 83, 57, 70, 50, 90, 54, 84, 53, 75, 49, 83, 57, 68};
   }

   private static int m2320(int var0, int var1) {
      return var1 ^ var0;
   }
}
