package net.minecraft.client.gui.inventory;

import io.netty.buffer.Unpooled;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerBeacon;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.potion.Potion;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiBeacon extends GuiContainer {
   private static final Logger logger = LogManager.getLogger();
   private static final ResourceLocation beaconGuiTextures = new ResourceLocation("textures/gui/container/beacon.png");
   private IInventory tileBeacon;
   private GuiBeacon.ConfirmButton beaconConfirmButton;
   private boolean buttonsNotDrawn;

   public GuiBeacon(InventoryPlayer var1, IInventory var2) {
      super(new ContainerBeacon(var1, var2));
      this.tileBeacon = var2;
      this.xSize = 230;
      this.ySize = 219;
   }

   @Override
   public void initGui() {
      super.initGui();
      this.buttonList.add(this.beaconConfirmButton = new GuiBeacon.ConfirmButton(-1, this.guiLeft + 164, this.guiTop + 107));
      this.buttonList.add(new GuiBeacon.CancelButton(-2, this.guiLeft + 190, this.guiTop + 107));
      this.buttonsNotDrawn = true;
      this.beaconConfirmButton.enabled = false;
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      int var1 = this.tileBeacon.getField(0);
      int var2 = this.tileBeacon.getField(1);
      int var3 = this.tileBeacon.getField(2);
      if (this.buttonsNotDrawn && var1 >= 0) {
         this.buttonsNotDrawn = false;

         for (int var4 = 0; var4 <= 2; var4++) {
            int var5 = TileEntityBeacon.effectsList[var4].length;
            int var6 = var5 * 22 + (var5 - 1) * 2;

            for (int var7 = 0; var7 < var5; var7++) {
               int var8 = TileEntityBeacon.effectsList[var4][var7].id;
               GuiBeacon.PowerButton var9 = new GuiBeacon.PowerButton(
                  var4 << 8 | var8, this.guiLeft + 76 + var7 * 24 - var6 / 2, this.guiTop + 22 + var4 * 25, var8, var4
               );
               this.buttonList.add(var9);
               if (var4 >= var1) {
                  var9.enabled = false;
               } else if (var8 == var2) {
                  var9.func_146140_b(true);
               }
            }
         }

         int var10 = TileEntityBeacon.effectsList[3].length + 1;
         int var11 = var10 * 22 + (var10 - 1) * 2;

         for (int var12 = 0; var12 < var10 - 1; var12++) {
            int var14 = TileEntityBeacon.effectsList[3][var12].id;
            GuiBeacon.PowerButton var15 = new GuiBeacon.PowerButton(768 | var14, this.guiLeft + 167 + var12 * 24 - var11 / 2, this.guiTop + 47, var14, 3);
            this.buttonList.add(var15);
            if (3 >= var1) {
               var15.enabled = false;
            } else if (var14 == var3) {
               var15.func_146140_b(true);
            }
         }

         if (var2 > 0) {
            GuiBeacon.PowerButton var13 = new GuiBeacon.PowerButton(768 | var2, this.guiLeft + 167 + (var10 - 1) * 24 - var11 / 2, this.guiTop + 47, var2, 3);
            this.buttonList.add(var13);
            if (3 >= var1) {
               var13.enabled = false;
            } else if (var2 == var3) {
               var13.func_146140_b(true);
            }
         }
      }

      this.beaconConfirmButton.enabled = this.tileBeacon.getStackInSlot(0) != null && var2 > 0;
   }

   @Override
   protected void actionPerformed(GuiButton var1) throws IOException {
      if (var1.id == -2) {
         this.mc2.displayGuiScreen((GuiScreen)null);
      } else if (var1.id == -1) {
         PacketBuffer var3 = new PacketBuffer(Unpooled.buffer());
         var3.writeInt(this.tileBeacon.getField(1));
         var3.writeInt(this.tileBeacon.getField(2));
         this.mc2.getNetHandler().addToSendQueue(new C17PacketCustomPayload("MC|Beacon", var3));
         this.mc2.displayGuiScreen((GuiScreen)null);
      } else if (var1 instanceof GuiBeacon.PowerButton) {
         if (((GuiBeacon.PowerButton)var1).func_146141_c()) {
            return;
         }

         int var2 = var1.id;
         int var5 = var2 & 0xFF;
         int var4 = var2 >> 8;
         if (var4 < 3) {
            this.tileBeacon.setField(1, var5);
         } else {
            this.tileBeacon.setField(2, var5);
         }

         this.buttonList.clear();
         this.initGui();
         this.updateScreen();
      }
   }

   @Override
   protected void drawGuiContainerForegroundLayer(int var1, int var2) {
      RenderHelper.disableStandardItemLighting();
      this.drawCenteredString(this.fontRendererObj, I18n.format("tile.beacon.primary"), 62, 10, 14737632);
      this.drawCenteredString(this.fontRendererObj, I18n.format("tile.beacon.secondary"), 169, 10, 14737632);

      for (GuiButton var4 : this.buttonList) {
         if (var4.isMouseOver()) {
            var4.drawButtonForegroundLayer(var1 - this.guiLeft, var2 - this.guiTop);
            break;
         }
      }

      RenderHelper.enableGUIStandardItemLighting();
   }

   @Override
   protected void drawGuiContainerBackgroundLayer(float var1, int var2, int var3) {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.mc2.getTextureManager().bindTexture(beaconGuiTextures);
      int var4 = (this.width - this.xSize) / 2;
      int var5 = (this.height - this.ySize) / 2;
      this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
      this.itemRender.zLevel = 100.0F;
      this.itemRender.renderItemAndEffectIntoGUI(new ItemStack(Items.emerald), var4 + 42, var5 + 109);
      this.itemRender.renderItemAndEffectIntoGUI(new ItemStack(Items.diamond), var4 + 42 + 22, var5 + 109);
      this.itemRender.renderItemAndEffectIntoGUI(new ItemStack(Items.gold_ingot), var4 + 42 + 44, var5 + 109);
      this.itemRender.renderItemAndEffectIntoGUI(new ItemStack(Items.iron_ingot), var4 + 42 + 66, var5 + 109);
      this.itemRender.zLevel = 0.0F;
   }

   static class Button extends GuiButton {
      private final ResourceLocation field_146145_o;
      private final int field_146144_p;
      private final int field_146143_q;
      private boolean field_146142_r;

      protected Button(int var1, int var2, int var3, ResourceLocation var4, int var5, int var6) {
         super(var1, var2, var3, 22, 22, "");
         this.field_146145_o = var4;
         this.field_146144_p = var5;
         this.field_146143_q = var6;
      }

      @Override
      public void drawButton(Minecraft var1, int var2, int var3) {
         if (this.visible) {
            var1.getTextureManager().bindTexture(GuiBeacon.beaconGuiTextures);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.hovered = var2 >= this.xPosition && var3 >= this.yPosition && var2 < this.xPosition + this.width && var3 < this.yPosition + this.height;
            int var5 = 0;
            if (!this.enabled) {
               var5 = 0 + this.width * 2;
            } else if (this.field_146142_r) {
               var5 = 0 + this.width * 1;
            } else if (this.hovered) {
               var5 = 0 + this.width * 3;
            }

            this.drawTexturedModalRect(this.xPosition, this.yPosition, var5, 219, this.width, this.height);
            if (!GuiBeacon.beaconGuiTextures.equals(this.field_146145_o)) {
               var1.getTextureManager().bindTexture(this.field_146145_o);
            }

            this.drawTexturedModalRect(this.xPosition + 2, this.yPosition + 2, this.field_146144_p, this.field_146143_q, 18, 18);
         }
      }

      public boolean func_146141_c() {
         return this.field_146142_r;
      }

      public void func_146140_b(boolean var1) {
         this.field_146142_r = var1;
      }
   }

   class CancelButton extends GuiBeacon.Button {
      public CancelButton(int var2, int var3, int var4) {
         super(var2, var3, var4, GuiBeacon.beaconGuiTextures, 112, 220);
      }

      @Override
      public void drawButtonForegroundLayer(int var1, int var2) {
         GuiBeacon.this.drawCreativeTabHoveringText(I18n.format("gui.cancel"), var1, var2);
      }
   }

   class ConfirmButton extends GuiBeacon.Button {
      public ConfirmButton(int var2, int var3, int var4) {
         super(var2, var3, var4, GuiBeacon.beaconGuiTextures, 90, 220);
      }

      @Override
      public void drawButtonForegroundLayer(int var1, int var2) {
         GuiBeacon.this.drawCreativeTabHoveringText(I18n.format("gui.done"), var1, var2);
      }
   }

   class PowerButton extends GuiBeacon.Button {
      private final int field_146149_p;
      private final int field_146148_q;

      public PowerButton(int var2, int var3, int var4, int var5, int var6) {
         super(
            var2,
            var3,
            var4,
            GuiContainer.inventoryBackground,
            0 + Potion.potionTypes[var5].getStatusIconIndex() % 8 * 18,
            198 + Potion.potionTypes[var5].getStatusIconIndex() / 8 * 18
         );
         this.field_146149_p = var5;
         this.field_146148_q = var6;
      }

      @Override
      public void drawButtonForegroundLayer(int var1, int var2) {
         String var3 = I18n.format(Potion.potionTypes[this.field_146149_p].getName());
         if (this.field_146148_q >= 3 && this.field_146149_p != Potion.regeneration.id) {
            var3 = var3 + " II";
         }

         GuiBeacon.this.drawCreativeTabHoveringText(var3, var1, var2);
      }
   }
}
