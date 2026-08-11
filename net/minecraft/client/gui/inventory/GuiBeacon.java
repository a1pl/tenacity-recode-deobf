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

    public GuiBeacon(InventoryPlayer par0, IInventory par1) {
        super(new ContainerBeacon(par0, par1));
        this.tileBeacon = par1;
        this.xSize = 230;
        this.ySize = 219;
    }

    @Override
    public void initGui() {
        super.initGui();
        this.buttonList
            .add(this.beaconConfirmButton = new GuiBeacon.ConfirmButton(-1, this.guiLeft + 164, this.guiTop + 107));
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
                        var4 << 8 | var8,
                        this.guiLeft + 76 + var7 * 24 - var6 / 2,
                        this.guiTop + 22 + var4 * 25,
                        var8,
                        var4
                    );
                    this.buttonList.add(var9);
                    if (var4 >= var1) {
                        var9.enabled = false;
                    } else if (var8 == var2) {
                        var9.func_146140_b(true);
                    }
                }
            }

            byte var10 = 3;
            int var11 = TileEntityBeacon.effectsList[var10].length + 1;
            int var12 = var11 * 22 + (var11 - 1) * 2;

            for (int var13 = 0; var13 < var11 - 1; var13++) {
                int var15 = TileEntityBeacon.effectsList[var10][var13].id;
                GuiBeacon.PowerButton var16 = new GuiBeacon.PowerButton(
                    var10 << 8 | var15, this.guiLeft + 167 + var13 * 24 - var12 / 2, this.guiTop + 47, var15, var10
                );
                this.buttonList.add(var16);
                if (var10 >= var1) {
                    var16.enabled = false;
                } else if (var15 == var3) {
                    var16.func_146140_b(true);
                }
            }

            if (var2 > 0) {
                GuiBeacon.PowerButton var14 = new GuiBeacon.PowerButton(
                    var10 << 8 | var2, this.guiLeft + 167 + (var11 - 1) * 24 - var12 / 2, this.guiTop + 47, var2, var10
                );
                this.buttonList.add(var14);
                if (var10 >= var1) {
                    var14.enabled = false;
                } else if (var2 == var3) {
                    var14.func_146140_b(true);
                }
            }
        }

        this.beaconConfirmButton.enabled = this.tileBeacon.getStackInSlot(0) != null && var2 > 0;
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.id == -2) {
            this.mc2.displayGuiScreen((GuiScreen)null);
        } else if (par0.id == -1) {
            String var2 = "MC|Beacon";
            PacketBuffer var3 = new PacketBuffer(Unpooled.buffer());
            var3.writeInt(this.tileBeacon.getField(1));
            var3.writeInt(this.tileBeacon.getField(2));
            this.mc2.getNetHandler().addToSendQueue(new C17PacketCustomPayload(var2, var3));
            this.mc2.displayGuiScreen((GuiScreen)null);
        } else if (par0 instanceof GuiBeacon.PowerButton) {
            if (((GuiBeacon.PowerButton)par0).func_146141_c()) {
                return;
            }

            int var5 = par0.id;
            int var6 = var5 & 0xFF;
            int var4 = var5 >> 8;
            if (var4 < 3) {
                this.tileBeacon.setField(1, var6);
            } else {
                this.tileBeacon.setField(2, var6);
            }

            this.buttonList.clear();
            this.initGui();
            this.updateScreen();
        }
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int par0, int par1) {
        RenderHelper.disableStandardItemLighting();
        this.drawCenteredString(this.fontRendererObj, I18n.format("tile.beacon.primary"), 62, 10, 14737632);
        this.drawCenteredString(this.fontRendererObj, I18n.format("tile.beacon.secondary"), 169, 10, 14737632);

        for (GuiButton var4 : this.buttonList) {
            if (var4.isMouseOver()) {
                var4.drawButtonForegroundLayer(par0 - this.guiLeft, par1 - this.guiTop);
                break;
            }
        }

        RenderHelper.enableGUIStandardItemLighting();
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float par0, int par1, int par2) {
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

        protected Button(int par0, int par1, int par2, ResourceLocation par3, int par4, int par5) {
            super(par0, par1, par2, 22, 22, "");
            this.field_146145_o = par3;
            this.field_146144_p = par4;
            this.field_146143_q = par5;
        }

        @Override
        public void drawButton(Minecraft par0, int par1, int par2) {
            if (this.visible) {
                par0.getTextureManager().bindTexture(GuiBeacon.beaconGuiTextures);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                this.hovered = par1 >= this.xPosition
                    && par2 >= this.yPosition
                    && par1 < this.xPosition + this.width
                    && par2 < this.yPosition + this.height;
                short var4 = 219;
                int var5 = 0;
                if (!this.enabled) {
                    var5 += this.width * 2;
                } else if (this.field_146142_r) {
                    var5 += this.width * 1;
                } else if (this.hovered) {
                    var5 += this.width * 3;
                }

                this.drawTexturedModalRect(this.xPosition, this.yPosition, var5, var4, this.width, this.height);
                if (!GuiBeacon.beaconGuiTextures.equals(this.field_146145_o)) {
                    par0.getTextureManager().bindTexture(this.field_146145_o);
                }

                this.drawTexturedModalRect(
                    this.xPosition + 2, this.yPosition + 2, this.field_146144_p, this.field_146143_q, 18, 18
                );
            }
        }

        public boolean func_146141_c() {
            return this.field_146142_r;
        }

        public void func_146140_b(boolean par0) {
            this.field_146142_r = par0;
        }
    }

    class CancelButton extends GuiBeacon.Button {
        public CancelButton(int par1, int par2, int par3) {
            super(par1, par2, par3, GuiBeacon.beaconGuiTextures, 112, 220);
        }

        @Override
        public void drawButtonForegroundLayer(int par0, int par1) {
            GuiBeacon.this.drawCreativeTabHoveringText(I18n.format("gui.cancel"), par0, par1);
        }
    }

    class ConfirmButton extends GuiBeacon.Button {
        public ConfirmButton(int par1, int par2, int par3) {
            super(par1, par2, par3, GuiBeacon.beaconGuiTextures, 90, 220);
        }

        @Override
        public void drawButtonForegroundLayer(int par0, int par1) {
            GuiBeacon.this.drawCreativeTabHoveringText(I18n.format("gui.done"), par0, par1);
        }
    }

    class PowerButton extends GuiBeacon.Button {
        private final int field_146149_p;
        private final int field_146148_q;

        public PowerButton(int par1, int par2, int par3, int par4, int par5) {
            super(
                par1,
                par2,
                par3,
                GuiContainer.inventoryBackground,
                0 + Potion.potionTypes[par4].getStatusIconIndex() % 8 * 18,
                198 + Potion.potionTypes[par4].getStatusIconIndex() / 8 * 18
            );
            this.field_146149_p = par4;
            this.field_146148_q = par5;
        }

        @Override
        public void drawButtonForegroundLayer(int par0, int par1) {
            String var3 = I18n.format(Potion.potionTypes[this.field_146149_p].getName());
            if (this.field_146148_q >= 3 && this.field_146149_p != Potion.regeneration.id) {
                var3 = var3 + " II";
            }

            GuiBeacon.this.drawCreativeTabHoveringText(var3, par0, par1);
        }
    }
}
