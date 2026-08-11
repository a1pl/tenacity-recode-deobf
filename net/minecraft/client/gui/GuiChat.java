package net.minecraft.client.gui;

import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.font.FontUtil;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.utils.font.CustomFont;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.config.DragManager;
import dev.tenacity.utils.animations.impl.EaseOutQuadAnimation;
import dev.tenacity.utils.objects.Dragging;
import dev.tenacity.Client;
import dev.tenacity.utils.font.AbstractFontRenderer;
import dev.tenacity.utils.misc.HoveringUtil;
import dev.tenacity.utils.render.RoundedUtil;
import dev.tenacity.module.impl.display.ArrayListMod;
import dev.tenacity.module.impl.render.Spotify;
import dev.tenacity.utils.client.TenacityViaPlatform;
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
import org.lwjglx.input.Keyboard;
import org.lwjglx.input.Mouse;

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
    Animation resetButtonHover;
    Spotify spotifyMod;
    ArrayListMod arraylistMod;
    public static Animation openingAnimation = new EaseOutQuadAnimation(175, 1.0, Direction.BACKWARDS);

    public GuiChat() {
    }

    public GuiChat(String par0) {
        this.defaultInputFieldText = par0;
    }

    @Override
    public void onGuiClosed() {
        openingAnimation.setDirection(Direction.BACKWARDS);
        Keyboard.enableRepeatEvents(false);
        this.mc2.ingameGUI.getChatGUI().resetScroll();
    }

    @Override
    public void updateScreen() {
        this.inputField.updateCursorCounter();
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        this.waitingOnAutocomplete = false;
        if (par1 == 15) {
            this.autocompletePlayerNames();
        } else {
            this.playerNamesFound = false;
        }

        if (par1 == 1) {
            openingAnimation.setDirection(Direction.BACKWARDS);
        } else if (par1 == 28 || par1 == 156) {
            String var3 = this.inputField.getText().trim();
            if (var3.length() > 0) {
                this.sendChatMessage(var3);
            }

            openingAnimation.setDirection(Direction.BACKWARDS);
        } else if (par1 == 200) {
            this.getSentHistory(-1);
        } else if (par1 == 208) {
            this.getSentHistory(1);
        } else if (par1 == 201) {
            this.mc2.ingameGUI.getChatGUI().scroll(this.mc2.ingameGUI.getChatGUI().getLineCount() - 1);
        } else if (par1 == 209) {
            this.mc2.ingameGUI.getChatGUI().scroll(-this.mc2.ingameGUI.getChatGUI().getLineCount() + 1);
        } else {
            this.inputField.textboxKeyTyped(par0, par1);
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
            this.spotifyMod = (Spotify)Client.INSTANCE.getModuleCollection().get(Spotify.class);
            this.arraylistMod = (ArrayListMod)Client.INSTANCE.getModuleCollection().get(ArrayListMod.class);
        }

        for (Dragging var2 : DragManager.draggables.values()) {
            if (!var2.hoverAnimation.getDirection().equals(Direction.BACKWARDS)) {
                var2.hoverAnimation.setDirection(Direction.BACKWARDS);
            }
        }

        openingAnimation = new EaseOutQuadAnimation(175, 1.0);
        this.resetButtonHover = new EaseOutQuadAnimation(250, 1.0);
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
    public void drawScreen(int par0, int par1, float par2) {
        if (openingAnimation.finished(Direction.BACKWARDS)) {
            this.mc2.displayGuiScreen((GuiScreen)null);
        } else {
            Gui.drawRect2(
                2.0,
                this.height - 14.0F * openingAnimation.getOutput().floatValue(),
                this.width - 4,
                12.0,
                Integer.MIN_VALUE
            );
            AbstractFontRenderer var4 = this.mc2.fontRendererObj;
            if (HUDMod.customFont.isEnabled()) {
                var4 = FontUtil.tenacityFont20;
            }

            this.inputField.font = var4;
            this.inputField.yPosition = this.height - 12.0F * openingAnimation.getOutput().floatValue();
            this.inputField.drawTextBox();
            IChatComponent var5 = this.mc2.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());
            if (var5 != null && var5.getChatStyle().getChatHoverEvent() != null) {
                this.handleComponentHover(var5, par0, par1);
            }

            DragManager.draggables.values().forEach(par2x -> {
                if (par2x.getModule().isEnabled()) {
                    if (par2x.getModule().equals(this.arraylistMod)) {
                        par2x.onDrawArraylist(this.arraylistMod, par0, par1);
                    } else {
                        par2x.onDraw(par0, par1);
                    }
                }
            });
            HUDMod var6 = (HUDMod)Client.INSTANCE.getModuleCollection().get(HUDMod.class);
            Pair var7 = HUDMod.getClientColors();
            boolean var8 = HoveringUtil.isHovering(this.width / 2.0F - 50.0F, 20.0F, 100.0F, 20.0F, par0, par1);
            this.resetButtonHover.setDirection(var8 ? Direction.FORWARDS : Direction.BACKWARDS);
            float var9 = (float)(0.5 + 0.5 * this.resetButtonHover.getOutput().floatValue());
            Color var10 = ColorUtil.interpolateColorsBackAndForth(
                15, 1, (Color)var7.getFirst(), (Color)var7.getSecond(), false
            );
            RoundedUtil.drawRoundOutline(
                this.width / 2.0F - 50.0F,
                20.0F,
                100.0F,
                20.0F,
                10.0F,
                2.0F,
                new Color(40, 40, 40, (int)(255.0F * var9)),
                var10
            );
            FontUtil.tenacityBoldFont20
                .drawCenteredString(
                    "Reset Draggables", this.width / 2.0F, 20.0F + FontUtil.tenacityBoldFont20.getMiddleOfBox(20.0F), -1
                );
            if (this.spotifyMod.isEnabled()) {
                float var11 = 0.0F;
                Dragging var12 = DragManager.draggables.get("spotify");

                for (String var16 : this.spotifyMod.buttons) {
                    CustomFont var17 = FontUtil.FontType.ICON.size(20);
                    boolean var18 = HoveringUtil.isHovering(
                        var12.getX() + 50.0F + 6.0F + var11,
                        var12.getY() + 50.0F - 19.0F,
                        var17.getStringWidth(var16),
                        var17.getHeight(),
                        par0,
                        par1
                    );
                    this.spotifyMod.buttonAnimations.get(var16).setDirection(var18 ? Direction.FORWARDS : Direction.BACKWARDS);
                    var11 += 15.0F;
                }

                this.spotifyMod.hoveringPause = HoveringUtil.isHovering(var12.getX(), var12.getY(), 50.0F, 50.0F, par0, par1);
            }

            super.drawScreen(par0, par1, par2);
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        if (par2 == 0) {
            IChatComponent var4 = this.mc2.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());
            if (this.handleComponentClick(var4)) {
                return;
            }
        }

        this.inputField.mouseClicked(par0, par1, par2);
        if (this.spotifyMod.isEnabled()) {
            float var11 = 0.0F;

            for (String var8 : this.spotifyMod.buttons) {
                Dragging var9 = DragManager.draggables.get("spotify");
                CustomFont var10 = FontUtil.FontType.ICON.size(20);
                if (HoveringUtil.isHovering(
                        var9.getX() + 50.0F + 6.0F + var11,
                        var9.getY() + 50.0F - 19.0F,
                        var10.getStringWidth(var8),
                        var10.getHeight(),
                        par0,
                        par1
                    )
                    && par2 == 0) {
                    TenacityViaPlatform.runAsync(() -> {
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
                TenacityViaPlatform.runAsync(() -> {
                    if (this.spotifyMod.api.isPlaying()) {
                        this.spotifyMod.api.pausePlayback();
                    } else {
                        this.spotifyMod.api.resumePlayback();
                    }
                });
            }
        }

        boolean var12 = HoveringUtil.isHovering(this.width / 2.0F - 100.0F, 20.0F, 200.0F, 20.0F, par0, par1);
        if (var12 && par2 == 0) {
            for (Dragging var14 : DragManager.draggables.values()) {
                var14.setX(var14.initialXVal);
                var14.setY(var14.initialYVal);
            }
        } else {
            DragManager.draggables.values().forEach(par3 -> {
                if (par3.getModule().isEnabled()) {
                    if (par3.getModule().equals(this.arraylistMod)) {
                        par3.onClickArraylist(this.arraylistMod, par0, par1, par2);
                    } else {
                        par3.onClick(par0, par1, par2);
                    }
                }
            });
            super.mouseClicked(par0, par1, par2);
        }
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        DragManager.draggables.values().forEach(par1x -> {
            if (par1x.getModule().isEnabled()) {
                par1x.onRelease(par2);
            }
        });
    }

    @Override
    protected void setText(String par0, boolean par1) {
        if (par1) {
            this.inputField.setText(par0);
        } else {
            this.inputField.writeText(par0);
        }
    }

    public void autocompletePlayerNames() {
        if (this.playerNamesFound) {
            this.inputField
                .deleteFromCursor(
                    this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false)
                        - this.inputField.getCursorPosition()
                );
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

            this.mc2
                .ingameGUI
                .getChatGUI()
                .printChatMessageWithOptionalDeletion(new ChatComponentText(var4.toString()), 1);
        }

        this.inputField.writeText(this.foundPlayerNames.get(this.autocompleteIndex++));
    }

    private void sendAutocompleteRequest(String par0, String par1) {
        if (par0.length() >= 1) {
            BlockPos var3 = null;
            if (this.mc2.objectMouseOver != null
                && this.mc2.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
                var3 = this.mc2.objectMouseOver.getBlockPos();
            }

            this.mc2.thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete(par0, var3));
            this.waitingOnAutocomplete = true;
        }
    }

    public void getSentHistory(int par0) {
        int var2 = this.sentHistoryCursor + par0;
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

    public void onAutocompleteResponse(String[] par0) {
        if (this.waitingOnAutocomplete) {
            this.playerNamesFound = false;
            this.foundPlayerNames.clear();

            for (String var5 : par0) {
                if (var5.length() > 0) {
                    this.foundPlayerNames.add(var5);
                }
            }

            String var6 = this.inputField
                .getText()
                .substring(this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false));
            String var7 = StringUtils.getCommonPrefix(par0);
            if (var7.length() > 0 && !var6.equalsIgnoreCase(var7)) {
                this.inputField
                    .deleteFromCursor(
                        this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false)
                            - this.inputField.getCursorPosition()
                    );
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
