package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Keyboard;

public class C61 extends Gui {
   public C213 font;
   private float f305;
   private float f306;
   private float f307 = 2.0F;
   private float f308 = 1.0F;
   private float f309;
   private float f310;
   private float f311 = 1.0F;
   private Color f312 = Color.WHITE;
   private Color f313 = C132.tripleColor(32);
   private Color f314 = new Color(224, 224, 224);
   private Color f315 = new Color(130, 130, 130);
   private String f316 = "";
   private String f317;
   private int f318 = 32;
   private boolean f319 = true;
   private boolean f320 = true;
   private boolean f321 = false;
   private boolean f322 = true;
   private boolean f323;
   private int f324;
   private int f325;
   private int f326;
   private final C148 f327 = new C324(250, 1.0);
   private final C148 f328 = new C324(750, 1.0);
   private final C311 f329 = new C311();
   private boolean f330 = true;

   public C61(C213 var1) {
      this.font = var1;
   }

   public C61(C213 var1, float var2, float var3, float var4, float var5) {
      this.font = var1;
      this.f305 = var2;
      this.f306 = var3;
      this.f309 = var4;
      this.f310 = var5;
   }

   private C407 m226() {
      return (C407)(C296.customFont.isEnabled() && this.font != null ? this.font : Minecraft.getMinecraft().fontRendererObj);
   }

   public void setText(String var1) {
      if (var1.length() > this.f318) {
         this.f316 = var1.substring(0, this.f318);
      } else {
         this.f316 = var1;
      }

      this.setCursorPositionZero();
   }

   public String getText() {
      return this.f316;
   }

   public String getSelectedText() {
      int var1 = Math.min(this.f325, this.f326);
      int var2 = Math.max(this.f325, this.f326);
      return this.f316.substring(var1, var2);
   }

   public void writeText(String var1) {
      String var2 = "";
      String var3 = ChatAllowedCharacters.filterAllowedCharacters(var1);
      int var4 = Math.min(this.f325, this.f326);
      int var5 = Math.max(this.f325, this.f326);
      int var6 = this.f318 - this.f316.length() - (var4 - var5);
      if (this.f316.length() > 0) {
         var2 = "" + this.f316.substring(0, var4);
      }

      int var7;
      if (var6 < var3.length()) {
         var2 = var2 + var3.substring(0, var6);
         var7 = var6;
      } else {
         var2 = var2 + var3;
         var7 = var3.length();
      }

      if (this.f316.length() > 0 && var5 < this.f316.length()) {
         var2 = var2 + this.f316.substring(var5);
      }

      this.f316 = var2;
      this.moveCursorBy(var4 - this.f326 + var7);
   }

   public void deleteWords(int var1) {
      if (this.f316.length() != 0) {
         if (this.f326 != this.f325) {
            this.writeText("");
         } else {
            this.deleteFromCursor(this.getNthWordFromCursor(var1) - this.f325);
         }
      }
   }

   public void deleteFromCursor(int var1) {
      if (this.f316.length() != 0) {
         if (this.f326 != this.f325) {
            this.writeText("");
         } else {
            boolean var2 = var1 < 0;
            int var3 = var2 ? this.f325 + var1 : this.f325;
            int var4 = var2 ? this.f325 : this.f325 + var1;
            String var5 = "";
            if (var3 >= 0) {
               var5 = this.f316.substring(0, var3);
            }

            if (var4 < this.f316.length()) {
               var5 = var5 + this.f316.substring(var4);
            }

            this.f316 = var5;
            if (var2) {
               this.moveCursorBy(var1);
            }
         }
      }
   }

   public int getNthWordFromCursor(int var1) {
      return this.getNthWordFromPos(var1, this.getCursorPosition());
   }

   public int getNthWordFromPos(int var1, int var2) {
      return this.func_146197_a(var1, var2);
   }

   public int func_146197_a(int var1, int var2) {
      int var3 = var2;
      boolean var4 = var1 < 0;
      int var5 = Math.abs(var1);

      for (int var6 = 0; var6 < var5; var6++) {
         if (!var4) {
            int var7 = this.f316.length();
            var3 = this.f316.indexOf(32, var3);
            if (var3 == -1) {
               var3 = var7;
            } else {
               while (var3 < var7 && this.f316.charAt(var3) == ' ') {
                  var3++;
               }
            }
         } else {
            while (var3 > 0 && this.f316.charAt(var3 - 1) == ' ') {
               var3--;
            }

            while (var3 > 0 && this.f316.charAt(var3 - 1) != ' ') {
               var3--;
            }
         }
      }

      return var3;
   }

   public void moveCursorBy(int var1) {
      this.setCursorPosition(this.f326 + var1);
   }

   public void setCursorPosition(int var1) {
      this.f325 = var1;
      int var2 = this.f316.length();
      this.f325 = MathHelper.clamp_int(this.f325, 0, var2);
      this.setSelectionPos(this.f325);
   }

   public void setCursorPositionZero() {
      this.setCursorPosition(0);
   }

   public void setCursorPositionEnd() {
      this.setCursorPosition(this.f316.length());
   }

   public boolean keyTyped(char var1, int var2) {
      if (!this.f323) {
         return false;
      } else {
         this.f329.reset();
         if (GuiScreen.isKeyComboCtrlA(var2)) {
            this.setCursorPositionEnd();
            this.setSelectionPos(0);
            return true;
         } else if (GuiScreen.isKeyComboCtrlC(var2)) {
            GuiScreen.setClipboardString(this.getSelectedText());
            return true;
         } else if (GuiScreen.isKeyComboCtrlV(var2)) {
            this.writeText(GuiScreen.getClipboardString());
            return true;
         } else if (GuiScreen.isKeyComboCtrlX(var2)) {
            GuiScreen.setClipboardString(this.getSelectedText());
            this.writeText("");
            return true;
         } else {
            switch (var2) {
               case 14:
                  if (GuiScreen.isCtrlKeyDown()) {
                     this.deleteWords(-1);
                  } else {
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
                     this.setSelectionPos(this.f316.length());
                  } else {
                     this.setCursorPositionEnd();
                  }

                  return true;
               case 211:
                  if (GuiScreen.isCtrlKeyDown()) {
                     this.deleteWords(1);
                  } else {
                     this.deleteFromCursor(1);
                  }

                  return true;
               default:
                  if (ChatAllowedCharacters.isAllowedCharacter(var1)) {
                     this.writeText(Character.toString(var1));
                     return true;
                  } else {
                     return false;
                  }
            }
         }
      }
   }

   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = C424.isHovering(this.f305, this.f306, this.f309, this.f310, var1, var2);
      if (this.f322) {
         this.setFocused(var4);
      }

      if (this.f323 && var4 && var3 == 0) {
         C407 var5 = this.m226();
         float var6 = this.f305;
         if (this.f317 != null && this.f317.equals("Search")) {
            var6 += 13.0F;
         }

         float var7 = var1 - var6;
         String var8 = var5.trimStringToWidth(this.f316.substring(this.f324), (int)this.getWidth());
         this.setCursorPosition(var5.trimStringToWidth(var8, (int)var7).length() + this.f324);
      }
   }

   public void drawTextBox() {
      if (this.getVisible()) {
         C407 var1 = this.m226();
         if (this.isFocused()) {
            Keyboard.enableRepeatEvents(true);
         }

         Color var2 = this.f314;
         if (this.f311 != 1.0F) {
            var2 = C132.applyOpacity(this.f314, this.f311);
         }

         float var3 = this.f305 + 3.0F;
         float var4 = this.f306 + (this.f320 ? var1.getMiddleOfBox(this.f310) : 4.0F);
         if (this.isDrawingBackground()) {
            if (this.f312 != null) {
               C438.drawRound(this.f305 - 1.0F, this.f306 - 1.0F, this.f309 + 2.0F, this.f310 + 2.0F, this.f307 + 1.0F, this.f312);
            }

            C438.drawRound(this.f305, this.f306, this.f309, this.f310, this.f307, C132.applyOpacity(this.f313, this.f308));
         } else {
            Gui.drawRect2(
               this.f305, this.f306 + this.f310 - 1.0F, this.f309, 1.0, C132.interpolateColor(this.f314, this.f315, this.f327.getOutput().floatValue())
            );
         }

         this.f327.setDirection(this.isFocused() ? C155.BACKWARDS : C155.FORWARDS);
         if (this.f317 != null) {
            Color var5 = C132.applyOpacity(C132.applyOpacity(this.f315, this.f311), this.f327.getOutput().floatValue());
            if (this.f317.equals("Search")) {
               C150.iconFont16
                  .drawString("B", var3 + 1.5F, this.f306 + C150.iconFont16.getMiddleOfBox(this.getHeight()), C132.applyOpacity(this.f315, this.f311));
               var3 += 15.0F;
            }

            if (this.f316.equals("") && !this.f327.finished(C155.BACKWARDS)) {
               var1.drawString(this.f317, var3, var4, var5);
            }
         }

         if (this.f321) {
            String var18 = this.f316;
            float var6 = var4;
            int var7 = 0;
            if (this.f316.isEmpty()) {
               boolean var22 = this.f329.hasTimeElapsed(2000L);
               if (this.isFocused()) {
                  if (var22) {
                     if (this.f328.isDone()) {
                        this.f328.changeDirection();
                     }
                  } else {
                     this.f328.setDirection(C155.FORWARDS);
                  }

                  Gui.drawRect2(var3 + 1.0F, var4 - 2.0F, 0.5, var1.getHeight() + 3, C132.applyOpacity(var2, this.f328.getOutput().floatValue()).getRGB());
               }
            } else {
               while (!var18.isEmpty()) {
                  String var8 = var1.trimStringToWidth(var18, (int)this.getWidth());
                  if (var8.isEmpty()) {
                     break;
                  }

                  int var9 = var8.length();
                  int var11 = var7 + var9;
                  boolean var12 = this.f325 >= var7 && this.f325 <= var11;
                  if (this.f325 == var11 && var11 < this.f316.length()) {
                     var12 = false;
                  }

                  if (var12 && this.f323) {
                     int var13 = this.f325 - var7;
                     String var14 = var8.substring(0, var13);
                     float var15 = var3;
                     if (!var14.isEmpty()) {
                        var15 = var1.drawStringWithShadow(var14, var3, var6, var2.getRGB()) + 0.5F;
                     }

                     if (var13 < var8.length()) {
                        var1.drawStringWithShadow(var8.substring(var13), var15 + 2.0F, var6, var2.getRGB());
                     }

                     boolean var17 = this.f329.hasTimeElapsed(2000L) || this.f325 == this.f316.length();
                     if (var17) {
                        if (this.f328.isDone()) {
                           this.f328.changeDirection();
                        }
                     } else {
                        this.f328.setDirection(C155.FORWARDS);
                     }

                     Gui.drawRect2(var15 + 1.0F, var6 - 2.0F, 0.5, var1.getHeight() + 3, C132.applyOpacity(var2, this.f328.getOutput().floatValue()).getRGB());
                  } else {
                     var1.drawStringWithShadow(var8, var3, var6, var2.getRGB());
                  }

                  var18 = var18.substring(var9);
                  var7 += var9;
                  var6 += var1.getHeight() + 3;
                  if (var6 + var1.getHeight() - 4.0F > this.f306 + this.f310) {
                     break;
                  }
               }
            }
         } else {
            int var19 = this.f325 - this.f324;
            int var20 = this.f326 - this.f324;
            String var21 = var1.trimStringToWidth(this.f316.substring(this.f324), (int)this.getWidth());
            boolean var23 = var19 >= 0 && var19 <= var21.length();
            boolean var24 = this.f323 && var23;
            float var10 = var3;
            if (var20 > var21.length()) {
               var20 = var21.length();
            }

            if (var21.length() > 0) {
               String var25 = var23 ? var21.substring(0, var19) : var21;
               var10 = var1.drawStringWithShadow(var25, var3, var4, var2.getRGB()) + 0.5F;
            }

            boolean var26 = this.f325 < this.f316.length() || this.f316.length() >= this.getMaxStringLength();
            float var27 = var10;
            if (!var23) {
               var27 = var19 > 0 ? var3 + this.f309 : var3;
            } else if (var26) {
               var27 = var10--;
            }

            if (var21.length() > 0 && var23 && var19 < var21.length()) {
               float var10000 = var1.drawStringWithShadow(var21.substring(var19), var10 + 2.0F, var4, var2.getRGB());
            }

            boolean var28 = this.f329.hasTimeElapsed(2000L) || var26;
            if (var24) {
               if (var28) {
                  if (this.f328.isDone()) {
                     this.f328.changeDirection();
                  }
               } else {
                  this.f328.setDirection(C155.FORWARDS);
               }

               Gui.drawRect2(var27 + 1.0F, var4 - 2.0F, 0.5, var1.getHeight() + 3, C132.applyOpacity(var2, this.f328.getOutput().floatValue()).getRGB());
            }

            if (var20 != var19) {
               int var29 = (int)(var3 + var1.getStringWidth(var21.substring(0, var20)));
               int var30 = var20 > var19 ? 2 : 0;
               float var16 = var20 > var19 ? 0.5F : 0.0F;
               this.m227(var27 + var30, var4 - 1.0F, var29 + var16, var4 + 1.0F + var1.getHeight());
            }
         }
      }
   }

   private void m227(float var1, float var2, float var3, float var4) {
      if (var1 < var3) {
         float var5 = var1;
         var1 = var3;
         var3 = var5;
      }

      if (var2 < var4) {
         float var7 = var2;
         var2 = var4;
         var4 = var7;
      }

      if (var3 > this.f305 + this.f309) {
         var3 = this.f305 + this.f309;
      }

      if (var1 > this.f305 + this.f309) {
         var1 = this.f305 + this.f309;
      }

      Tessellator var8 = Tessellator.getInstance();
      WorldRenderer var6 = var8.getWorldRenderer();
      GlStateManager.color(0.0F, 0.0F, 255.0F, 255.0F);
      GlStateManager.disableTexture2D();
      GlStateManager.enableColorLogic();
      GlStateManager.colorLogicOp(5387);
      var6.begin(7, DefaultVertexFormats.POSITION);
      var6.pos(var1, var4, 0.0).endVertex();
      var6.pos(var3, var4, 0.0).endVertex();
      var6.pos(var3, var2, 0.0).endVertex();
      var6.pos(var1, var2, 0.0).endVertex();
      var8.draw();
      GlStateManager.disableColorLogic();
      GlStateManager.enableTexture2D();
   }

   public void setMaxStringLength(int var1) {
      this.f318 = var1;
      if (this.f316.length() > var1) {
         this.f316 = this.f316.substring(0, var1);
      }
   }

   public int getMaxStringLength() {
      return this.f318;
   }

   public int getCursorPosition() {
      return this.f325;
   }

   public void setTextColor(Color var1) {
      this.f314 = var1;
   }

   public void setDisabledTextColour(Color var1) {
      this.f315 = var1;
   }

   public int getSelectionEnd() {
      return this.f326;
   }

   public float getWidth() {
      boolean var1 = this.f317 != null && this.f317.equals("Search");
      return this.isDrawingBackground() ? this.f309 - (var1 ? 17 : 4) : this.f309;
   }

   public float getRealWidth() {
      return this.isDrawingBackground() ? this.f309 - 4.0F : this.f309;
   }

   public float getHeight() {
      return this.f310;
   }

   public void setSelectionPos(int var1) {
      int var2 = this.f316.length();
      if (var1 > var2) {
         var1 = var2;
      }

      if (var1 < 0) {
         var1 = 0;
      }

      this.f326 = var1;
      C407 var3 = this.m226();
      if (var3 != null) {
         if (this.f324 > var2) {
            this.f324 = var2;
         }

         float var4 = this.getWidth();
         String var5 = var3.trimStringToWidth(this.f316.substring(this.f324), (int)var4);
         int var6 = var5.length() + this.f324;
         if (var1 == this.f324) {
            this.f324 = this.f324 - var3.trimStringToWidth(this.f316, (int)var4, true).length();
         }

         if (var1 > var6) {
            this.f324 += var1 - var6;
         } else if (var1 <= this.f324) {
            this.f324 = this.f324 - (this.f324 - var1);
         }

         this.f324 = MathHelper.clamp_int(this.f324, 0, var2);
      }
   }

   public void setCanLoseFocus(boolean var1) {
      this.f322 = var1;
   }

   public boolean getVisible() {
      return this.f330;
   }

   public void setVisible(boolean var1) {
      this.f330 = var1;
   }

   public void setFont(C213 var1) {
      this.font = var1;
   }

   public float getXPosition() {
      return this.f305;
   }

   public float getYPosition() {
      return this.f306;
   }

   public float getRadius() {
      return this.f307;
   }

   public float getAlpha() {
      return this.f308;
   }

   public void setXPosition(float var1) {
      this.f305 = var1;
   }

   public void setYPosition(float var1) {
      this.f306 = var1;
   }

   public void setRadius(float var1) {
      this.f307 = var1;
   }

   public void setAlpha(float var1) {
      this.f308 = var1;
   }

   public void setWidth(float var1) {
      this.f309 = var1;
   }

   public void setHeight(float var1) {
      this.f310 = var1;
   }

   public void setTextAlpha(float var1) {
      this.f311 = var1;
   }

   public void setOutline(Color var1) {
      this.f312 = var1;
   }

   public void setFill(Color var1) {
      this.f313 = var1;
   }

   public Color getOutline() {
      return this.f312;
   }

   public Color getFill() {
      return this.f313;
   }

   public void setBackgroundText(String var1) {
      this.f317 = var1;
   }

   public void setDrawingBackground(boolean var1) {
      this.f319 = var1;
   }

   public boolean isDrawingBackground() {
      return this.f319;
   }

   public void setCenterText(boolean var1) {
      this.f320 = var1;
   }

   public boolean isCenterText() {
      return this.f320;
   }

   public void setMultiline(boolean var1) {
      this.f321 = var1;
   }

   public boolean isMultiline() {
      return this.f321;
   }

   public void setFocused(boolean var1) {
      this.f323 = var1;
   }

   public boolean isFocused() {
      return this.f323;
   }
}
