package net.minecraft.client.gui.inventory;

import java.io.IOException;
import net.minecraft.block.Block;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ChatComponentText;
import org.lwjglx.input.Keyboard;

public class GuiEditSign extends GuiScreen {
    private TileEntitySign tileSign;
    private int updateCounter;
    private int editLine;
    private GuiButton doneBtn;

    public GuiEditSign(TileEntitySign par0) {
        this.tileSign = par0;
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        Keyboard.enableRepeatEvents(true);
        this.buttonList
            .add(this.doneBtn = new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120, I18n.format("gui.done")));
        this.tileSign.setEditable(false);
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        NetHandlerPlayClient var1 = this.mc2.getNetHandler();
        if (var1 != null) {
            var1.addToSendQueue(new C12PacketUpdateSign(this.tileSign.getPos(), this.tileSign.signText));
        }

        this.tileSign.setEditable(true);
    }

    @Override
    public void updateScreen() {
        this.updateCounter++;
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled && par0.id == 0) {
            this.tileSign.markDirty();
            this.mc2.displayGuiScreen((GuiScreen)null);
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        if (par1 == 200) {
            this.editLine = this.editLine - 1 & 3;
        }

        if (par1 == 208 || par1 == 28 || par1 == 156) {
            this.editLine = this.editLine + 1 & 3;
        }

        String var3 = this.tileSign.signText[this.editLine].getUnformattedText();
        if (par1 == 14 && var3.length() > 0) {
            var3 = var3.substring(0, var3.length() - 1);
        }

        if (ChatAllowedCharacters.isAllowedCharacter(par0) && this.fontRendererObj.getStringWidth(var3 + par0) <= 90.0F
            )
         {
            var3 = var3 + par0;
        }

        this.tileSign.signText[this.editLine] = new ChatComponentText(var3);
        if (par1 == 1) {
            this.actionPerformed(this.doneBtn);
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, I18n.format("sign.edit"), this.width / 2, 40, 16777215);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.pushMatrix();
        GlStateManager.translate(this.width / 2, 0.0F, 50.0F);
        float var4 = 93.75F;
        GlStateManager.scale(-var4, -var4, -var4);
        GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
        Block var5 = this.tileSign.getBlockType();
        if (var5 == Blocks.standing_sign) {
            float var6 = this.tileSign.getBlockMetadata() * 360 / 16.0F;
            GlStateManager.rotate(var6, 0.0F, 1.0F, 0.0F);
            GlStateManager.translate(0.0F, -1.0625F, 0.0F);
        } else {
            int var8 = this.tileSign.getBlockMetadata();
            float var7 = 0.0F;
            if (var8 == 2) {
                var7 = 180.0F;
            }

            if (var8 == 4) {
                var7 = 90.0F;
            }

            if (var8 == 5) {
                var7 = -90.0F;
            }

            GlStateManager.rotate(var7, 0.0F, 1.0F, 0.0F);
            GlStateManager.translate(0.0F, -1.0625F, 0.0F);
        }

        if (this.updateCounter / 6 % 2 == 0) {
            this.tileSign.lineBeingEdited = this.editLine;
        }

        TileEntityRendererDispatcher.instance.renderTileEntityAt(this.tileSign, -0.5, -0.75, -0.5, 0.0F);
        this.tileSign.lineBeingEdited = -1;
        GlStateManager.popMatrix();
        super.drawScreen(par0, par1, par2);
    }
}
