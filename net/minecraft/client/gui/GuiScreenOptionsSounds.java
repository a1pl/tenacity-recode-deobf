package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class GuiScreenOptionsSounds extends GuiScreen {
    private final GuiScreen field_146505_f;
    private final GameSettings game_settings_4;
    protected String field_146507_a = "Options";
    private String field_146508_h;

    public GuiScreenOptionsSounds(GuiScreen par0, GameSettings par1) {
        this.field_146505_f = par0;
        this.game_settings_4 = par1;
    }

    @Override
    public void initGui() {
        int var1 = 0;
        this.field_146507_a = I18n.format("options.sounds.title");
        this.field_146508_h = I18n.format("options.off");
        this.buttonList
            .add(
                new GuiScreenOptionsSounds.Button(
                    SoundCategory.MASTER.getCategoryId(),
                    this.width / 2 - 155 + var1 % 2 * 160,
                    this.height / 6 - 12 + 24 * (var1 >> 1),
                    SoundCategory.MASTER,
                    true
                )
            );
        var1 += 2;

        for (SoundCategory var5 : SoundCategory.values()) {
            if (var5 != SoundCategory.MASTER) {
                this.buttonList
                    .add(
                        new GuiScreenOptionsSounds.Button(
                            var5.getCategoryId(),
                            this.width / 2 - 155 + var1 % 2 * 160,
                            this.height / 6 - 12 + 24 * (var1 >> 1),
                            var5,
                            false
                        )
                    );
                var1++;
            }
        }

        this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, I18n.format("gui.done")));
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled && par0.id == 200) {
            this.mc2.gameSettings.saveOptions();
            this.mc2.displayGuiScreen(this.field_146505_f);
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.field_146507_a, this.width / 2, 15, 16777215);
        super.drawScreen(par0, par1, par2);
    }

    protected String getSoundVolume(SoundCategory par0) {
        float var2 = this.game_settings_4.getSoundLevel(par0);
        return var2 == 0.0F ? this.field_146508_h : (int)(var2 * 100.0F) + "%";
    }

    class Button extends GuiButton {
        private final SoundCategory field_146153_r;
        private final String field_146152_s;
        public float field_146156_o = 1.0F;
        public boolean field_146155_p;

        public Button(int par1, int par2, int par3, SoundCategory par4, boolean par5) {
            super(par1, par2, par3, par5 ? 310 : 150, 20, "");
            this.field_146153_r = par4;
            this.field_146152_s = I18n.format("soundCategory." + par4.getCategoryName());
            this.displayString = this.field_146152_s + ": " + GuiScreenOptionsSounds.this.getSoundVolume(par4);
            this.field_146156_o = GuiScreenOptionsSounds.this.game_settings_4.getSoundLevel(par4);
        }

        @Override
        protected int getHoverState(boolean par0) {
            return 0;
        }

        @Override
        protected void mouseDragged(Minecraft par0, int par1, int par2) {
            if (this.visible) {
                if (this.field_146155_p) {
                    this.field_146156_o = (float)(par1 - (this.xPosition + 4)) / (this.width - 8);
                    this.field_146156_o = MathHelper.clamp_float(this.field_146156_o, 0.0F, 1.0F);
                    par0.gameSettings.setSoundLevel(this.field_146153_r, this.field_146156_o);
                    par0.gameSettings.saveOptions();
                    this.displayString = this.field_146152_s
                        + ": "
                        + GuiScreenOptionsSounds.this.getSoundVolume(this.field_146153_r);
                }

                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                this.drawTexturedModalRect(
                    this.xPosition + (int)(this.field_146156_o * (this.width - 8)), this.yPosition, 0, 66, 4, 20
                );
                this.drawTexturedModalRect(
                    this.xPosition + (int)(this.field_146156_o * (this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20
                );
            }
        }

        @Override
        public boolean mousePressed(Minecraft par0, int par1, int par2) {
            if (super.mousePressed(par0, par1, par2)) {
                this.field_146156_o = (float)(par1 - (this.xPosition + 4)) / (this.width - 8);
                this.field_146156_o = MathHelper.clamp_float(this.field_146156_o, 0.0F, 1.0F);
                par0.gameSettings.setSoundLevel(this.field_146153_r, this.field_146156_o);
                par0.gameSettings.saveOptions();
                this.displayString = this.field_146152_s
                    + ": "
                    + GuiScreenOptionsSounds.this.getSoundVolume(this.field_146153_r);
                this.field_146155_p = true;
                return true;
            } else {
                return false;
            }
        }

        @Override
        public void playPressSound(SoundHandler par0) {
        }

        @Override
        public void mouseReleased(int par0, int par1) {
            if (this.field_146155_p) {
                if (this.field_146153_r == SoundCategory.MASTER) {
                    float var3 = 1.0F;
                } else {
                    GuiScreenOptionsSounds.this.game_settings_4.getSoundLevel(this.field_146153_r);
                }

                GuiScreenOptionsSounds.this.mc2
                    .getSoundHandler()
                    .playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
            }

            this.field_146155_p = false;
        }
    }
}
