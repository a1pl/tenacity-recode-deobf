package net.minecraft.client.gui;

import a.modules.impl.render.C132;
import a.core.util.C148;
import a.core.enum.C150;
import a.core.enum.C155;
import a.core.util.C179;
import a.modules.impl.render.C213;
import a.modules.impl.render.C296;
import a.core.util.C321;
import a.core.util.C324;
import a.modules.impl.render.C336;
import a.modules.impl.render.C359;
import a.modules.impl.render.C407;
import a.core.util.C424;
import a.modules.impl.render.C438;
import a.modules.impl.render.C457;
import a.modules.impl.render.C54;
import a.core.util.C92;
import com.google.common.collect.Lists;
import java.awt.Color;
import java.io.IOException;
import java.util.List;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiChat extends GuiScreen {
   private static final Logger logger = LogManager.getLogger();
   private String historyBuffer = "";
   private int sentHistoryCursor = -1;
   private boolean playerNamesFound;
   private boolean waitingOnAutocomplete;
   private int autocompleteIndex;
   private List<String> foundPlayerNames = Lists.newArrayList();
   protected GuiTextField inputField;
   private String defaultInputFieldText = "";
   C148 resetButtonHover;
   C54 spotifyMod;
   C457 arraylistMod;
   public static C148 openingAnimation = new C324(175, 1.0, C155.BACKWARDS);

   public GuiChat() {
   }

   public GuiChat(String var1) {
      this.defaultInputFieldText = var1;
   }

   @Override
   public void onGuiClosed() {
      openingAnimation.setDirection(C155.BACKWARDS);
      Keyboard.enableRepeatEvents(false);
      this.mc2.ingameGUI.getChatGUI().resetScroll();
   }

   @Override
   public void updateScreen() {
      this.inputField.updateCursorCounter();
   }

   @Override
   protected void keyTyped(char var1, int var2) throws IOException {
      this.waitingOnAutocomplete = false;
      if (var2 == 15) {
         this.autocompletePlayerNames();
      } else {
         this.playerNamesFound = false;
      }

      if (var2 == 1) {
         openingAnimation.setDirection(C155.BACKWARDS);
      } else if (var2 == 28 || var2 == 156) {
         String var3 = this.inputField.getText().trim();
         if (var3.length() > 0) {
            this.sendChatMessage(var3);
         }

         openingAnimation.setDirection(C155.BACKWARDS);
      } else if (var2 == 200) {
         this.getSentHistory(-1);
      } else if (var2 == 208) {
         this.getSentHistory(1);
      } else if (var2 == 201) {
         this.mc2.ingameGUI.getChatGUI().scroll(this.mc2.ingameGUI.getChatGUI().getLineCount() - 1);
      } else if (var2 == 209) {
         this.mc2.ingameGUI.getChatGUI().scroll(-this.mc2.ingameGUI.getChatGUI().getLineCount() + 1);
      } else {
         this.inputField.textboxKeyTyped(var1, var2);
      }
   }

   @Override
   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         if (var1 > 1) {
            var1 = 1;
         }

         if (var1 < -1) {
            var1 = -1;
         }

         if (!isShiftKeyDown()) {
            var1 *= 7;
         }

         this.mc2.ingameGUI.getChatGUI().scroll(var1);
      }
   }

   @Override
   public void initGui() {
      if (this.spotifyMod == null) {
         this.spotifyMod = (C54)C359.INSTANCE.getModuleCollection().get(C54.class);
         this.arraylistMod = (C457)C359.INSTANCE.getModuleCollection().get(C457.class);
      }

      for (C336 var2 : C321.draggables.values()) {
         if (!var2.hoverAnimation.getDirection().equals(C155.BACKWARDS)) {
            var2.hoverAnimation.setDirection(C155.BACKWARDS);
         }
      }

      openingAnimation = new C324(175, 1.0);
      this.resetButtonHover = new C324(250, 1.0);
      Keyboard.enableRepeatEvents(true);
      this.sentHistoryCursor = this.mc2.ingameGUI.getChatGUI().getSentMessages().size();
      this.inputField = new GuiTextField(0, this.fontRendererObj, 4, this.height - 12, this.width - 4, 12);
      this.inputField.setMaxStringLength(100);
      this.inputField.setEnableBackgroundDrawing(false);
      this.inputField.setFocused(true);
      this.inputField.setText(this.defaultInputFieldText);
      this.inputField.setCanLoseFocus(false);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      if (openingAnimation.finished(C155.BACKWARDS)) {
         this.mc2.displayGuiScreen((GuiScreen)null);
      } else {
         Gui.drawRect2(2.0, this.height - 14.0F * openingAnimation.getOutput().floatValue(), this.width - 4, 12.0, Integer.MIN_VALUE);
         Object var4 = this.mc2.fontRendererObj;
         if (C296.customFont.isEnabled()) {
            var4 = C150.tenacityFont20;
         }

         this.inputField.font = (C407)var4;
         this.inputField.yPosition = this.height - 12.0F * openingAnimation.getOutput().floatValue();
         this.inputField.drawTextBox();
         IChatComponent var5 = this.mc2.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());
         if (var5 != null && var5.getChatStyle().getChatHoverEvent() != null) {
            this.handleComponentHover(var5, var1, var2);
         }

         C321.draggables.values().forEach(var3x -> {
            if (var3x.getModule().isEnabled()) {
               if (var3x.getModule().equals(this.arraylistMod)) {
                  var3x.onDrawArraylist(this.arraylistMod, var1, var2);
               } else {
                  var3x.onDraw(var1, var2);
               }
            }
         });
         C296 var10000 = (C296)C359.INSTANCE.getModuleCollection().get(C296.class);
         C179 var7 = C296.getClientColors();
         boolean var8 = C424.isHovering(this.width / 2.0F - 50.0F, 20.0F, 100.0F, 20.0F, var1, var2);
         this.resetButtonHover.setDirection(var8 ? C155.FORWARDS : C155.BACKWARDS);
         float var9 = (float)(0.5 + 0.5 * this.resetButtonHover.getOutput().floatValue());
         Color var10 = C132.interpolateColorsBackAndForth(15, 1, (Color)var7.getFirst(), (Color)var7.getSecond(), false);
         C438.drawRoundOutline(this.width / 2.0F - 50.0F, 20.0F, 100.0F, 20.0F, 10.0F, 2.0F, new Color(40, 40, 40, (int)(255.0F * var9)), var10);
         C150.tenacityBoldFont20.drawCenteredString("Reset Draggables", this.width / 2.0F, 20.0F + C150.tenacityBoldFont20.getMiddleOfBox(20.0F), -1);
         if (this.spotifyMod.isEnabled()) {
            float var11 = 0.0F;
            C336 var12 = C321.draggables.get("spotify");

            for (String var16 : this.spotifyMod.buttons) {
               C213 var17 = C150.FontType.ICON.size(20);
               boolean var18 = C424.isHovering(
                  var12.getX() + 50.0F + 6.0F + var11, var12.getY() + 50.0F - 19.0F, var17.getStringWidth(var16), var17.getHeight(), var1, var2
               );
               this.spotifyMod.buttonAnimations.get(var16).setDirection(var18 ? C155.FORWARDS : C155.BACKWARDS);
               var11 += 15.0F;
            }

            this.spotifyMod.hoveringPause = C424.isHovering(var12.getX(), var12.getY(), 50.0F, 50.0F, var1, var2);
         }

         super.drawScreen(var1, var2, var3);
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) throws IOException {
      if (var3 == 0) {
         IChatComponent var4 = this.mc2.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());
         if (this.handleComponentClick(var4)) {
            return;
         }
      }

      this.inputField.mouseClicked(var1, var2, var3);
      if (this.spotifyMod.isEnabled()) {
         float var11 = 0.0F;

         for (String var8 : this.spotifyMod.buttons) {
            C336 var9 = C321.draggables.get("spotify");
            C213 var10 = C150.FontType.ICON.size(20);
            if (C424.isHovering(var9.getX() + 50.0F + 6.0F + var11, var9.getY() + 50.0F - 19.0F, var10.getStringWidth(var8), var10.getHeight(), var1, var2)
               && var3 == 0) {
               C92.runAsync(() -> {
                  switch (var8) {
                     case "h":
                        this.spotifyMod.api.skipToPreviousTrack();
                        break;
                     case "k":
                        this.spotifyMod.api.skipTrack();
                        break;
                     case "l":
                        this.spotifyMod.api.toggleShuffleState();
                  }
               });
               return;
            }

            var11 += 15.0F;
         }

         if (this.spotifyMod.hoveringPause) {
            C92.runAsync(() -> {
               if (this.spotifyMod.api.isPlaying()) {
                  this.spotifyMod.api.pausePlayback();
               } else {
                  this.spotifyMod.api.resumePlayback();
               }
            });
         }
      }

      boolean var12 = C424.isHovering(this.width / 2.0F - 100.0F, 20.0F, 200.0F, 20.0F, var1, var2);
      if (var12 && var3 == 0) {
         for (C336 var14 : C321.draggables.values()) {
            var14.setX(var14.initialXVal);
            var14.setY(var14.initialYVal);
         }
      } else {
         C321.draggables.values().forEach(var4x -> {
            if (var4x.getModule().isEnabled()) {
               if (var4x.getModule().equals(this.arraylistMod)) {
                  var4x.onClickArraylist(this.arraylistMod, var1, var2, var3);
               } else {
                  var4x.onClick(var1, var2, var3);
               }
            }
         });
         super.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      C321.draggables.values().forEach(var1x -> {
         if (var1x.getModule().isEnabled()) {
            var1x.onRelease(var3);
         }
      });
   }

   @Override
   protected void setText(String var1, boolean var2) {
      if (var2) {
         this.inputField.setText(var1);
      } else {
         this.inputField.writeText(var1);
      }
   }

   public void autocompletePlayerNames() {
      if (this.playerNamesFound) {
         this.inputField.deleteFromCursor(this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false) - this.inputField.getCursorPosition());
         if (this.autocompleteIndex >= this.foundPlayerNames.size()) {
            this.autocompleteIndex = 0;
         }
      } else {
         int var1 = this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false);
         this.foundPlayerNames.clear();
         this.autocompleteIndex = 0;
         String var2 = this.inputField.getText().substring(var1).toLowerCase();
         String var3 = this.inputField.getText().substring(0, this.inputField.getCursorPosition());
         this.sendAutocompleteRequest(var3, var2);
         if (this.foundPlayerNames.isEmpty()) {
            return;
         }

         this.playerNamesFound = true;
         this.inputField.deleteFromCursor(var1 - this.inputField.getCursorPosition());
      }

      if (this.foundPlayerNames.size() > 1) {
         StringBuilder var4 = new StringBuilder();

         for (String var6 : this.foundPlayerNames) {
            if (var4.length() > 0) {
               var4.append(", ");
            }

            var4.append(var6);
         }

         this.mc2.ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(new ChatComponentText(var4.toString()), 1);
      }

      this.inputField.writeText(this.foundPlayerNames.get(this.autocompleteIndex++));
   }

   private void sendAutocompleteRequest(String var1, String var2) {
      if (var1.length() >= 1) {
         BlockPos var3 = null;
         if (this.mc2.objectMouseOver != null && this.mc2.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            var3 = this.mc2.objectMouseOver.getBlockPos();
         }

         this.mc2.thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete(var1, var3));
         this.waitingOnAutocomplete = true;
      }
   }

   public void getSentHistory(int var1) {
      int var2 = this.sentHistoryCursor + var1;
      int var3 = this.mc2.ingameGUI.getChatGUI().getSentMessages().size();
      var2 = MathHelper.clamp_int(var2, 0, var3);
      if (var2 != this.sentHistoryCursor) {
         if (var2 == var3) {
            this.sentHistoryCursor = var3;
            this.inputField.setText(this.historyBuffer);
         } else {
            if (this.sentHistoryCursor == var3) {
               this.historyBuffer = this.inputField.getText();
            }

            this.inputField.setText(this.mc2.ingameGUI.getChatGUI().getSentMessages().get(var2));
            this.sentHistoryCursor = var2;
         }
      }
   }

   public void onAutocompleteResponse(String[] var1) {
      if (this.waitingOnAutocomplete) {
         this.playerNamesFound = false;
         this.foundPlayerNames.clear();

         for (String var5 : var1) {
            if (var5.length() > 0) {
               this.foundPlayerNames.add(var5);
            }
         }

         String var6 = this.inputField.getText().substring(this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false));
         String var7 = StringUtils.getCommonPrefix(var1);
         if (var7.length() > 0 && !var6.equalsIgnoreCase(var7)) {
            this.inputField
               .deleteFromCursor(this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false) - this.inputField.getCursorPosition());
            this.inputField.writeText(var7);
         } else if (this.foundPlayerNames.size() > 0) {
            this.playerNamesFound = true;
            this.autocompletePlayerNames();
         }
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }
}
