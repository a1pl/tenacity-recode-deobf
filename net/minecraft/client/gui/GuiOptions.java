package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.EnumDifficulty;

public class GuiOptions extends GuiScreen implements GuiYesNoCallback {
    private static final GameSettings.Options[] field_146440_f = new GameSettings.Options[]{GameSettings.Options.FOV};
    private final GuiScreen field_146441_g;
    private final GameSettings game_settings_1;
    private GuiButton field_175357_i;
    private GuiLockIconButton field_175356_r;
    protected String field_146442_a = "Options";

    public GuiOptions(GuiScreen par0, GameSettings par1) {
        this.field_146441_g = par0;
        this.game_settings_1 = par1;
    }

    @Override
    public void initGui() {
        int var1 = 0;
        this.field_146442_a = I18n.format("options.title");

        for (GameSettings.Options var5 : field_146440_f) {
            if (var5.getEnumFloat()) {
                this.buttonList
                    .add(
                        new GuiOptionSlider(
                            var5.returnEnumOrdinal(),
                            this.width / 2 - 155 + var1 % 2 * 160,
                            this.height / 6 - 12 + 24 * (var1 >> 1),
                            var5
                        )
                    );
            } else {
                GuiOptionButton var6 = new GuiOptionButton(
                    var5.returnEnumOrdinal(),
                    this.width / 2 - 155 + var1 % 2 * 160,
                    this.height / 6 - 12 + 24 * (var1 >> 1),
                    var5,
                    this.game_settings_1.getKeyBinding(var5)
                );
                this.buttonList.add(var6);
            }

            var1++;
        }

        if (this.mc2.theWorld != null) {
            EnumDifficulty var7 = this.mc2.theWorld.getDifficulty();
            this.field_175357_i = new GuiButton(
                108,
                this.width / 2 - 155 + var1 % 2 * 160,
                this.height / 6 - 12 + 24 * (var1 >> 1),
                150,
                20,
                this.func_175355_a(var7)
            );
            this.buttonList.add(this.field_175357_i);
            if (this.mc2.isSingleplayer() && !this.mc2.theWorld.getWorldInfo().isHardcoreModeEnabled()) {
                this.field_175357_i.setWidth(this.field_175357_i.getButtonWidth() - 20);
                this.field_175356_r = new GuiLockIconButton(
                    109,
                    this.field_175357_i.xPosition + this.field_175357_i.getButtonWidth(),
                    this.field_175357_i.yPosition
                );
                this.buttonList.add(this.field_175356_r);
                this.field_175356_r.func_175229_b(this.mc2.theWorld.getWorldInfo().isDifficultyLocked());
                this.field_175356_r.enabled = !this.field_175356_r.func_175230_c();
                this.field_175357_i.enabled = !this.field_175356_r.func_175230_c();
            } else {
                this.field_175357_i.enabled = false;
            }
        }

        this.buttonList
            .add(
                new GuiButton(
                    110,
                    this.width / 2 - 155,
                    this.height / 6 + 48 - 6,
                    150,
                    20,
                    I18n.format("options.skinCustomisation")
                )
            );
        this.buttonList
            .add(
                new GuiButton(
                    8675309, this.width / 2 + 5, this.height / 6 + 48 - 6, 150, 20, "Super Secret Settings..."
                ) {
                    @Override
                    public void playPressSound(SoundHandler par0) {
                        SoundEventAccessorComposite var2 = par0.getRandomSoundFromCategories(
                            SoundCategory.ANIMALS,
                            SoundCategory.BLOCKS,
                            SoundCategory.MOBS,
                            SoundCategory.PLAYERS,
                            SoundCategory.WEATHER
                        );
                        if (var2 != null) {
                            par0.playSound(PositionedSoundRecord.create(var2.getSoundEventLocation(), 0.5F));
                        }
                    }
                }
            );
        this.buttonList
            .add(
                new GuiButton(
                    106, this.width / 2 - 155, this.height / 6 + 72 - 6, 150, 20, I18n.format("options.sounds")
                )
            );
        this.buttonList
            .add(
                new GuiButton(107, this.width / 2 + 5, this.height / 6 + 72 - 6, 150, 20, I18n.format("options.stream"))
            );
        this.buttonList
            .add(
                new GuiButton(
                    101, this.width / 2 - 155, this.height / 6 + 96 - 6, 150, 20, I18n.format("options.video")
                )
            );
        this.buttonList
            .add(
                new GuiButton(
                    100, this.width / 2 + 5, this.height / 6 + 96 - 6, 150, 20, I18n.format("options.controls")
                )
            );
        this.buttonList
            .add(
                new GuiButton(
                    102, this.width / 2 - 155, this.height / 6 + 120 - 6, 150, 20, I18n.format("options.language")
                )
            );
        this.buttonList
            .add(
                new GuiButton(
                    103, this.width / 2 + 5, this.height / 6 + 120 - 6, 150, 20, I18n.format("options.chat.title")
                )
            );
        this.buttonList
            .add(
                new GuiButton(
                    105, this.width / 2 - 155, this.height / 6 + 144 - 6, 150, 20, I18n.format("options.resourcepack")
                )
            );
        this.buttonList
            .add(
                new GuiButton(
                    104, this.width / 2 + 5, this.height / 6 + 144 - 6, 150, 20, I18n.format("options.snooper.view")
                )
            );
        this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, I18n.format("gui.done")));
    }

    public String func_175355_a(EnumDifficulty par0) {
        ChatComponentText var2 = new ChatComponentText("");
        var2.appendSibling(new ChatComponentTranslation("options.difficulty"));
        var2.appendText(": ");
        var2.appendSibling(new ChatComponentTranslation(par0.getDifficultyResourceKey()));
        return var2.getFormattedText();
    }

    @Override
    public void confirmClicked(boolean par0, int par1) {
        this.mc2.displayGuiScreen(this);
        if (par1 == 109 && par0 && this.mc2.theWorld != null) {
            this.mc2.theWorld.getWorldInfo().setDifficultyLocked(true);
            this.field_175356_r.func_175229_b(true);
            this.field_175356_r.enabled = false;
            this.field_175357_i.enabled = false;
        }
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id < 100 && par0 instanceof GuiOptionButton) {
                GameSettings.Options var2 = ((GuiOptionButton)par0).returnEnumOptions();
                this.game_settings_1.setOptionValue(var2, 1);
                par0.displayString = this.game_settings_1.getKeyBinding(GameSettings.Options.getEnumOptions(par0.id));
            }

            if (par0.id == 108) {
                this.mc2
                    .theWorld
                    .getWorldInfo()
                    .setDifficulty(
                        EnumDifficulty.getDifficultyEnum(this.mc2.theWorld.getDifficulty().getDifficultyId() + 1)
                    );
                this.field_175357_i.displayString = this.func_175355_a(this.mc2.theWorld.getDifficulty());
            }

            if (par0.id == 109) {
                this.mc2
                    .displayGuiScreen(
                        new GuiYesNo(
                            this,
                            new ChatComponentTranslation("difficulty.lock.title").getFormattedText(),
                            new ChatComponentTranslation(
                                    "difficulty.lock.question",
                                    new ChatComponentTranslation(
                                        this.mc2.theWorld.getWorldInfo().getDifficulty().getDifficultyResourceKey()
                                    )
                                )
                                .getFormattedText(),
                            109
                        )
                    );
            }

            if (par0.id == 110) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(new GuiCustomizeSkin(this));
            }

            if (par0.id == 8675309) {
                this.mc2.entityRenderer.activateNextShader();
            }

            if (par0.id == 101) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(new GuiVideoSettings(this, this.game_settings_1));
            }

            if (par0.id == 100) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(new GuiControls(this, this.game_settings_1));
            }

            if (par0.id == 102) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(new GuiLanguage(this, this.game_settings_1, this.mc2.getLanguageManager()));
            }

            if (par0.id == 103) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(new ScreenChatOptions(this, this.game_settings_1));
            }

            if (par0.id == 104) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(new GuiSnooper(this, this.game_settings_1));
            }

            if (par0.id == 200) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(this.field_146441_g);
            }

            if (par0.id == 105) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(new GuiScreenResourcePacks(this));
            }

            if (par0.id == 106) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(new GuiScreenOptionsSounds(this, this.game_settings_1));
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.field_146442_a, this.width / 2, 15, 16777215);
        super.drawScreen(par0, par1, par2);
    }
}
