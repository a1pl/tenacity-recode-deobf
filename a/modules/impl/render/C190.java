package a.modules.impl.render;

import com.google.common.base.Predicate;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiPageButtonList;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Keyboard;

public class C190 extends Gui {
   private final int f1074;
   private final int f1075;
   private final C213 f1076;
   public int width;
   public int bottomBarColor = -1;
   public int textColor = -1;
   public int cursorColor = -1;
   public int xPosition;
   public int yPosition;
   public String placeholder;
   public double placeHolderTextX;
   private String f1077 = "";
   private int f1078 = 32;
   private int f1079;
   private boolean f1080 = true;
   private boolean f1081 = true;
   private boolean f1082;
   private boolean f1083 = true;
   private int f1084;
   private int f1085;
   private int f1086;
   private int f1087 = 14737632;
   private int f1088 = 7368816;
   private boolean f1089 = true;
   private GuiPageButtonList.GuiResponder f1090;
   private Predicate<String> f1091 = var0 -> true;

   public C190(String var1, int var2, int var3, int var4, int var5, int var6, C213 var7) {
      this.placeholder = var1;
      this.f1074 = var2;
      this.xPosition = var3;
      this.yPosition = var4;
      this.width = var5;
      this.f1075 = var6;
      this.f1076 = var7;
      this.placeHolderTextX = (this.xPosition + this.width) / 2.0F;
   }

   public C190(String var1, int var2, int var3, int var4, int var5, int var6, C213 var7, int var8) {
      this.placeholder = var1;
      this.f1074 = var2;
      this.xPosition = var3;
      this.yPosition = var4;
      this.width = var5;
      this.f1075 = var6;
      this.f1076 = var7;
      this.textColor = var8;
      this.placeHolderTextX = (this.xPosition + this.width) / 2.0F;
   }

   public void func_175207_a(GuiPageButtonList.GuiResponder var1) {
      this.f1090 = var1;
   }

   public void updateCursorCounter() {
      this.f1079++;
   }

   public String getText() {
      return this.f1077;
   }

   public void setText(String var1) {
      if (this.f1091.apply(var1)) {
         if (var1.length() > this.f1078) {
            this.f1077 = var1.substring(0, this.f1078);
         } else {
            this.f1077 = var1;
         }

         this.setCursorPositionEnd();
      }
   }

   public String getSelectedText() {
      int var1 = this.f1085 < this.f1086 ? this.f1085 : this.f1086;
      int var2 = this.f1085 < this.f1086 ? this.f1086 : this.f1085;
      return this.f1077.substring(var1, var2);
   }

   public void func_175205_a(Predicate<String> var1) {
      this.f1091 = var1;
   }

   public void writeText(String var1) {
      String var2 = "";
      String var3 = ChatAllowedCharacters.filterAllowedCharacters(var1);
      int var4 = Math.min(this.f1085, this.f1086);
      int var5 = Math.max(this.f1085, this.f1086);
      int var6 = this.f1078 - this.f1077.length() - (var4 - var5);
      if (this.f1077.length() > 0) {
         var2 = "" + this.f1077.substring(0, var4);
      }

      int var7;
      if (var6 < var3.length()) {
         var2 = var2 + var3.substring(0, var6);
         var7 = var6;
      } else {
         var2 = var2 + var3;
         var7 = var3.length();
      }

      if (this.f1077.length() > 0 && var5 < this.f1077.length()) {
         var2 = var2 + this.f1077.substring(var5);
      }

      if (this.f1091.apply(var2)) {
         this.f1077 = var2;
         this.moveCursorBy(var4 - this.f1086 + var7);
         if (this.f1090 != null) {
            this.f1090.func_175319_a(this.f1074, this.f1077);
         }
      }
   }

   public void deleteWords(int var1) {
      if (this.f1077.length() != 0) {
         if (this.f1086 != this.f1085) {
            this.writeText("");
         } else {
            this.deleteFromCursor(this.getNthWordFromCursor(var1) - this.f1085);
         }
      }
   }

   public void drawTextBox() {
      this.drawTextBox(this.f1077, false);
   }

   public void drawPasswordBox() {
      this.drawTextBox(this.f1077, true);
   }

   public void deleteFromCursor(int var1) {
      if (this.f1077.length() != 0) {
         if (this.f1086 != this.f1085) {
            this.writeText("");
         } else {
            boolean var2 = var1 < 0;
            int var3 = var2 ? this.f1085 + var1 : this.f1085;
            int var4 = var2 ? this.f1085 : this.f1085 + var1;
            String var5 = "";
            if (var3 >= 0) {
               var5 = this.f1077.substring(0, var3);
            }

            if (var4 < this.f1077.length()) {
               var5 = var5 + this.f1077.substring(var4);
            }

            if (this.f1091.apply(var5)) {
               this.f1077 = var5;
               if (var2) {
                  this.moveCursorBy(var1);
               }

               if (this.f1090 != null) {
                  this.f1090.func_175319_a(this.f1074, this.f1077);
               }
            }
         }
      }
   }

   public int getId() {
      return this.f1074;
   }

   public int getNthWordFromCursor(int var1) {
      return this.getNthWordFromPos(var1, this.getCursorPosition());
   }

   public int getNthWordFromPos(int var1, int var2) {
      return this.func_146197_a(var1, var2, true);
   }

   public int func_146197_a(int var1, int var2, boolean var3) {
      int var4 = var2;
      boolean var5 = var1 < 0;
      int var6 = Math.abs(var1);

      for (int var7 = 0; var7 < var6; var7++) {
         if (!var5) {
            int var8 = this.f1077.length();
            var4 = this.f1077.indexOf(32, var4);
            if (var4 == -1) {
               var4 = var8;
            } else {
               while (var3 && var4 < var8 && this.f1077.charAt(var4) == ' ') {
                  var4++;
               }
            }
         } else {
            while (var3 && var4 > 0 && this.f1077.charAt(var4 - 1) == ' ') {
               var4--;
            }

            while (var4 > 0 && this.f1077.charAt(var4 - 1) != ' ') {
               var4--;
            }
         }
      }

      return var4;
   }

   public void moveCursorBy(int var1) {
      this.setCursorPosition(this.f1086 + var1);
   }

   public void setCursorPositionZero() {
      this.setCursorPosition(0);
   }

   public void setCursorPositionEnd() {
      this.setCursorPosition(this.f1077.length());
   }

   public boolean textboxKeyTyped(char var1, int var2) {
      if (!this.f1082) {
         return false;
      } else if (GuiScreen.isKeyComboCtrlA(var2)) {
         this.setCursorPositionEnd();
         this.setSelectionPos(0);
         return true;
      } else if (GuiScreen.isKeyComboCtrlC(var2)) {
         GuiScreen.setClipboardString(this.getSelectedText());
         return true;
      } else if (GuiScreen.isKeyComboCtrlV(var2)) {
         if (this.f1083) {
            this.writeText(GuiScreen.getClipboardString());
         }

         return true;
      } else if (GuiScreen.isKeyComboCtrlX(var2)) {
         GuiScreen.setClipboardString(this.getSelectedText());
         if (this.f1083) {
            this.writeText("");
         }

         return true;
      } else {
         switch (var2) {
            case 14:
               if (GuiScreen.isCtrlKeyDown()) {
                  if (this.f1083) {
                     this.deleteWords(-1);
                  }
               } else if (this.f1083) {
                  this.deleteFromCursor(-1);
               }

               return true;
            case 199:
               if (GuiScreen.isShiftKeyDown()) {
                  this.setSelectionPos(0);
               } else {
                  this.setCursorPositionZero();
               }

               return true;
            case 203:
               if (GuiScreen.isShiftKeyDown()) {
                  if (GuiScreen.isCtrlKeyDown()) {
                     this.setSelectionPos(this.getNthWordFromPos(-1, this.getSelectionEnd()));
                  } else {
                     this.setSelectionPos(this.getSelectionEnd() - 1);
                  }
               } else if (GuiScreen.isCtrlKeyDown()) {
                  this.setCursorPosition(this.getNthWordFromCursor(-1));
               } else {
                  this.moveCursorBy(-1);
               }

               return true;
            case 205:
               if (GuiScreen.isShiftKeyDown()) {
                  if (GuiScreen.isCtrlKeyDown()) {
                     this.setSelectionPos(this.getNthWordFromPos(1, this.getSelectionEnd()));
                  } else {
                     this.setSelectionPos(this.getSelectionEnd() + 1);
                  }
               } else if (GuiScreen.isCtrlKeyDown()) {
                  this.setCursorPosition(this.getNthWordFromCursor(1));
               } else {
                  this.moveCursorBy(1);
               }

               return true;
            case 207:
               if (GuiScreen.isShiftKeyDown()) {
                  this.setSelectionPos(this.f1077.length());
               } else {
                  this.setCursorPositionEnd();
               }

               return true;
            case 211:
               if (GuiScreen.isCtrlKeyDown()) {
                  if (this.f1083) {
                     this.deleteWords(1);
                  }
               } else if (this.f1083) {
                  this.deleteFromCursor(1);
               }

               return true;
            default:
               if (ChatAllowedCharacters.isAllowedCharacter(var1)) {
                  if (this.f1083) {
                     this.writeText(Character.toString(var1));
                  }

                  return true;
               } else {
                  return false;
               }
         }
      }
   }

   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = var1 >= this.xPosition && var1 < this.xPosition + this.width && var2 >= this.yPosition && var2 < this.yPosition + this.f1075;
      if (this.f1081) {
         this.setFocused(var4);
      }

      if (this.f1082 && var4 && var3 == 0) {
         int var5 = var1 - this.xPosition;
         if (this.f1080) {
            var5 -= 4;
         }

         String var6 = this.f1076.trimStringToWidth(this.f1077.substring(this.f1084), this.getWidth());
         this.setCursorPosition(this.f1076.trimStringToWidth(var6, var5).length() + this.f1084);
      }
   }

   public void drawTextBox(String var1, boolean var2) {
      if (var2) {
         var1 = var1.replaceAll(".", "*");
      }

      if (this.getVisible()) {
         if (this.getEnableBackgroundDrawing()) {
            C333.resetColor();
            drawRect(this.xPosition, this.yPosition + this.f1075, this.xPosition + this.width, this.yPosition + this.f1075 + 1, this.bottomBarColor);
         }

         C333.resetColor();
         int var3 = this.textColor;
         int var4 = this.f1085 - this.f1084;
         int var5 = this.f1086 - this.f1084;
         String var6 = this.f1076.trimStringToWidth(var1.substring(this.f1084), this.getWidth());
         boolean var7 = var4 >= 0 && var4 <= var6.length();
         boolean var8 = this.f1082 && this.f1079 / 6 % 2 == 0 && var7;
         int var9 = this.f1080 ? this.xPosition + 4 : this.xPosition;
         int var10 = this.f1080 ? this.yPosition + (this.f1075 - 8) / 4 : this.yPosition;
         int var11 = var9;
         if (!this.f1082 && this.placeholder != null && var1.isEmpty()) {
            this.f1076.drawCenteredString(this.placeholder, (float)this.placeHolderTextX, var10, this.textColor);
         }

         if (var5 > var6.length()) {
            var5 = var6.length();
         }

         if (var6.length() > 0) {
            String var12 = var7 ? var6.substring(0, var4) : var6;
            var11 = this.f1076.drawString(var12, var9, var10, var3);
         }

         boolean var15 = this.f1085 < var1.length() || var1.length() >= this.getMaxStringLength();
         int var13 = var11;
         if (!var7) {
            var13 = var4 > 0 ? var9 + this.width : var9;
         } else if (var15) {
            var13 = var11 - 1;
            var11--;
         }

         if (var6.length() > 0 && var7 && var4 < var6.length()) {
            C333.resetColor();
            this.f1076.drawString(var6.substring(var4), var11 + 6.0F, var10, var3);
         }

         if (var8) {
            C333.resetColor();
            if (var15) {
               Gui.drawRect(var13 + 4, var10 - 1, var13 + 5, var10 + 1 + this.f1076.getHeight(), this.cursorColor);
            } else if (System.currentTimeMillis() % 1000L < 500L) {
               this.f1076.drawString("|", var13 + 2.0F, var10 - 0.5F, this.textColor);
            }
         }

         if (var5 != var4) {
            int var14 = (int)(var9 + this.f1076.getStringWidth(var6.substring(0, var5)));
            this.m946(var13, var10 - 1, var14 - 1, var10 + 1 + this.f1076.getHeight());
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void m946(int var1, int var2, int var3, int var4) {
      if (var1 < var3) {
         int var5 = var1;
         var1 = var3;
         var3 = var5;
      }

      if (var2 < var4) {
         int var7 = var2;
         var2 = var4;
         var4 = var7;
      }

      if (var3 > this.xPosition + this.width) {
         var3 = this.xPosition + this.width;
      }

      if (var1 > this.xPosition + this.width) {
         var1 = this.xPosition + this.width;
      }

      Tessellator var8 = Tessellator.getInstance();
      WorldRenderer var6 = var8.getWorldRenderer();
      GlStateManager.color(0.0F, 0.0F, 255.0F, 255.0F);
      C258.setup2DRendering();
      GlStateManager.enableColorLogic();
      GlStateManager.colorLogicOp(5387);
      var6.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var6.pos(var1, var4, 0.0).endVertex();
      var6.pos(var3, var4, 0.0).endVertex();
      var6.pos(var3, var2, 0.0).endVertex();
      var6.pos(var1, var2, 0.0).endVertex();
      var8.draw();
      GlStateManager.disableColorLogic();
      C258.end2DRendering();
   }

   public int getMaxStringLength() {
      return this.f1078;
   }

   public void setMaxStringLength(int var1) {
      this.f1078 = var1;
      if (this.f1077.length() > var1) {
         this.f1077 = this.f1077.substring(0, var1);
      }
   }

   public int getCursorPosition() {
      return this.f1085;
   }

   public void setCursorPosition(int var1) {
      this.f1085 = var1;
      int var2 = this.f1077.length();
      this.f1085 = MathHelper.clamp_int(this.f1085, 0, var2);
      this.setSelectionPos(this.f1085);
   }

   public boolean getEnableBackgroundDrawing() {
      return this.f1080;
   }

   public void setEnableBackgroundDrawing(boolean var1) {
      this.f1080 = var1;
   }

   public void setTextColor(int var1) {
      this.f1087 = var1;
   }

   public void setDisabledTextColour(int var1) {
      this.f1088 = var1;
   }

   public boolean isFocused() {
      return this.f1082;
   }

   public void setFocused(boolean var1) {
      if (var1 && !this.f1082) {
         this.f1079 = 0;
      }

      this.f1082 = var1;
      Keyboard.enableRepeatEvents(var1);
   }

   public void setEnabled(boolean var1) {
      this.f1083 = var1;
   }

   public int getSelectionEnd() {
      return this.f1086;
   }

   public int getWidth() {
      return this.getEnableBackgroundDrawing() ? this.width - 8 : this.width;
   }

   public void setSelectionPos(int var1) {
      int var2 = this.f1077.length();
      if (var1 > var2) {
         var1 = var2;
      }

      if (var1 < 0) {
         var1 = 0;
      }

      this.f1086 = var1;
      if (this.f1076 != null) {
         if (this.f1084 > var2) {
            this.f1084 = var2;
         }

         int var3 = this.getWidth();
         String var4 = this.f1076.trimStringToWidth(this.f1077.substring(this.f1084), var3);
         int var5 = var4.length() + this.f1084;
         if (var1 == this.f1084) {
            this.f1084 = this.f1084 - this.f1076.trimStringToWidth(this.f1077, var3, true).length();
         }

         if (var1 > var5) {
            this.f1084 += var1 - var5;
         } else if (var1 <= this.f1084) {
            this.f1084 = this.f1084 - (this.f1084 - var1);
         }

         this.f1084 = MathHelper.clamp_int(this.f1084, 0, var2);
      }
   }

   public void setCanLoseFocus(boolean var1) {
      this.f1081 = var1;
   }

   public boolean getVisible() {
      return this.f1089;
   }

   public void setVisible(boolean var1) {
      this.f1089 = var1;
   }
}
