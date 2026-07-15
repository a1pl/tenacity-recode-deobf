package net.optifine.shaders.gui;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;
import net.minecraft.src.Config;
import net.optifine.Lang;
import net.optifine.shaders.IShaderPack;
import net.optifine.shaders.Shaders;
import net.optifine.util.ResUtils;

class GuiSlotShaders extends GuiSlot {
   private ArrayList shaderslist;
   private int selectedIndex;
   private long lastClickedCached = 0L;
   final GuiShaders shadersGui;

   public GuiSlotShaders(GuiShaders var1, int var2, int var3, int var4, int var5, int var6) {
      super(var1.getMc(), var2, var3, var4, var5, var6);
      this.shadersGui = var1;
      this.updateList();
      this.amountScrolled = 0.0F;
      int var7 = this.selectedIndex * var6;
      int var8 = (var5 - var4) / 2;
      if (var7 > var8) {
         this.scrollBy(var7 - var8);
      }
   }

   @Override
   public int getListWidth() {
      return this.width - 20;
   }

   public void updateList() {
      this.shaderslist = Shaders.listOfShaders();
      this.selectedIndex = 0;
      int var1 = 0;

      for (int var2 = this.shaderslist.size(); var1 < var2; var1++) {
         if (((String)this.shaderslist.get(var1)).equals(Shaders.currentShaderName)) {
            this.selectedIndex = var1;
            break;
         }
      }
   }

   @Override
   protected int getSize() {
      return this.shaderslist.size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      if (var1 != this.selectedIndex || this.lastClicked != this.lastClickedCached) {
         String var5 = (String)this.shaderslist.get(var1);
         IShaderPack var6 = Shaders.getShaderPack(var5);
         if (this.checkCompatible(var6, var1)) {
            this.selectIndex(var1);
         }
      }
   }

   private void selectIndex(int var1) {
      this.selectedIndex = var1;
      this.lastClickedCached = this.lastClicked;
      Shaders.setShaderPack((String)this.shaderslist.get(var1));
      Shaders.uninit();
      this.shadersGui.updateButtons();
   }

   private boolean checkCompatible(IShaderPack var1, final int var2) {
      if (var1 == null) {
         return true;
      } else {
         InputStream var3 = var1.getResourceAsStream("/shaders/shaders.properties");
         Properties var4 = ResUtils.readProperties(var3, "Shaders");
         if (var4 == null) {
            return true;
         } else {
            String var6 = var4.getProperty("version.1.8.9");
            if (var6 == null) {
               return true;
            } else {
               var6 = var6.trim();
               int var8 = Config.compareRelease("M5", var6);
               if (var8 >= 0) {
                  return true;
               } else {
                  String var9 = ("HD_U_" + var6).replace('_', ' ');
                  String var10 = I18n.format("of.message.shaders.nv1", var9);
                  String var11 = I18n.format("of.message.shaders.nv2");
                  GuiYesNoCallback var12 = new GuiYesNoCallback() {
                     @Override
                     public void confirmClicked(boolean var1, int var2x) {
                        if (var1) {
                           GuiSlotShaders.this.selectIndex(var2);
                        }

                        GuiSlotShaders.this.mc.displayGuiScreen(GuiSlotShaders.this.shadersGui);
                     }
                  };
                  GuiYesNo var13 = new GuiYesNo(var12, var10, var11, 0);
                  this.mc.displayGuiScreen(var13);
                  return false;
               }
            }
         }
      }
   }

   @Override
   protected boolean isSelected(int var1) {
      return var1 == this.selectedIndex;
   }

   @Override
   protected int getScrollBarX() {
      return this.width - 6;
   }

   @Override
   protected int getContentHeight() {
      return this.getSize() * 18;
   }

   @Override
   protected void drawBackground() {
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      String var7 = (String)this.shaderslist.get(var1);
      if (var7.equals("OFF")) {
         var7 = Lang.get("of.options.shaders.packNone");
      } else if (var7.equals("(internal)")) {
         var7 = Lang.get("of.options.shaders.packDefault");
      }

      this.shadersGui.drawCenteredString(var7, this.width / 2, var3 + 1, 14737632);
   }

   public int getSelectedIndex() {
      return this.selectedIndex;
   }
}
