package net.minecraft.client.gui.achievement;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.IProgressMeter;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityList;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatCrafting;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.stats.StatList;
import net.minecraft.util.ResourceLocation;
import org.lwjglx.input.Mouse;

public class GuiStats extends GuiScreen implements IProgressMeter {
    protected GuiScreen parentScreen;
    protected String screenTitle = "Select world";
    private GuiStats.StatsGeneral generalStats;
    private GuiStats.StatsItem itemStats;
    private GuiStats.StatsBlock blockStats;
    private GuiStats.StatsMobsList mobStats;
    private StatFileWriter field_146546_t;
    private GuiSlot displaySlot;
    private boolean doesGuiPauseGame = true;

    public GuiStats(GuiScreen par0, StatFileWriter par1) {
        this.parentScreen = par0;
        this.field_146546_t = par1;
    }

    @Override
    public void initGui() {
        this.screenTitle = I18n.format("gui.stats");
        this.doesGuiPauseGame = true;
        this.mc2
            .getNetHandler()
            .addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.REQUEST_STATS));
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        if (this.displaySlot != null) {
            this.displaySlot.handleMouseInput();
        }
    }

    public void func_175366_f() {
        this.generalStats = new GuiStats.StatsGeneral(this.mc2);
        this.generalStats.registerScrollButtons(1, 1);
        this.itemStats = new GuiStats.StatsItem(this.mc2);
        this.itemStats.registerScrollButtons(1, 1);
        this.blockStats = new GuiStats.StatsBlock(this.mc2);
        this.blockStats.registerScrollButtons(1, 1);
        this.mobStats = new GuiStats.StatsMobsList(this.mc2);
        this.mobStats.registerScrollButtons(1, 1);
    }

    public void createButtons() {
        this.buttonList.add(new GuiButton(0, this.width / 2 + 4, this.height - 28, 150, 20, I18n.format("gui.done")));
        this.buttonList
            .add(new GuiButton(1, this.width / 2 - 160, this.height - 52, 80, 20, I18n.format("stat.generalButton")));
        GuiButton var1;
        this.buttonList
            .add(
                var1 = new GuiButton(2, this.width / 2 - 80, this.height - 52, 80, 20, I18n.format("stat.blocksButton"))
            );
        GuiButton var2;
        this.buttonList
            .add(var2 = new GuiButton(3, this.width / 2, this.height - 52, 80, 20, I18n.format("stat.itemsButton")));
        GuiButton var3;
        this.buttonList
            .add(var3 = new GuiButton(4, this.width / 2 + 80, this.height - 52, 80, 20, I18n.format("stat.mobsButton")));
        if (this.blockStats.getSize() == 0) {
            var1.enabled = false;
        }

        if (this.itemStats.getSize() == 0) {
            var2.enabled = false;
        }

        if (this.mobStats.getSize() == 0) {
            var3.enabled = false;
        }
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id == 0) {
                this.mc2.displayGuiScreen(this.parentScreen);
            } else if (par0.id == 1) {
                this.displaySlot = this.generalStats;
            } else if (par0.id == 3) {
                this.displaySlot = this.itemStats;
            } else if (par0.id == 2) {
                this.displaySlot = this.blockStats;
            } else if (par0.id == 4) {
                this.displaySlot = this.mobStats;
            } else {
                this.displaySlot.actionPerformed(par0);
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        if (this.doesGuiPauseGame) {
            this.drawDefaultBackground();
            this.drawCenteredString(
                this.fontRendererObj,
                I18n.format("multiplayer.downloadingStats"),
                this.width / 2,
                this.height / 2,
                16777215
            );
            this.drawCenteredString(
                this.fontRendererObj,
                lanSearchStates[(int)(Minecraft.getSystemTime() / 150L % lanSearchStates.length)],
                this.width / 2,
                this.height / 2 + this.fontRendererObj.FONT_HEIGHT * 2,
                16777215
            );
        } else {
            this.displaySlot.drawScreen(par0, par1, par2);
            this.drawCenteredString(this.fontRendererObj, this.screenTitle, this.width / 2, 20, 16777215);
            super.drawScreen(par0, par1, par2);
        }
    }

    @Override
    public void doneLoading() {
        if (this.doesGuiPauseGame) {
            this.func_175366_f();
            this.createButtons();
            this.displaySlot = this.generalStats;
            this.doesGuiPauseGame = false;
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return !this.doesGuiPauseGame;
    }

    private void drawStatsScreen(int par0, int par1, Item par2) {
        this.drawButtonBackground(par0 + 1, par1 + 1);
        GlStateManager.enableRescaleNormal();
        RenderHelper.enableGUIStandardItemLighting();
        this.itemRender.renderItemIntoGUI(new ItemStack(par2, 1, 0), par0 + 2, par1 + 2);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableRescaleNormal();
    }

    private void drawButtonBackground(int par0, int par1) {
        this.drawSprite(par0, par1, 0, 0);
    }

    private void drawSprite(int par0, int par1, int par2, int par3) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc2.getTextureManager().bindTexture(statIcons);
        float var5 = 0.0078125F;
        float var6 = 0.0078125F;
        byte var7 = 18;
        byte var8 = 18;
        Tessellator var9 = Tessellator.getInstance();
        WorldRenderer var10 = var9.getWorldRenderer();
        var10.begin(7, DefaultVertexFormats.POSITION_TEX);
        var10.pos(par0 + 0, par1 + 18, zLevel).tex((par2 + 0) * 0.0078125F, (par3 + 18) * 0.0078125F).endVertex();
        var10.pos(par0 + 18, par1 + 18, zLevel).tex((par2 + 18) * 0.0078125F, (par3 + 18) * 0.0078125F).endVertex();
        var10.pos(par0 + 18, par1 + 0, zLevel).tex((par2 + 18) * 0.0078125F, (par3 + 0) * 0.0078125F).endVertex();
        var10.pos(par0 + 0, par1 + 0, zLevel).tex((par2 + 0) * 0.0078125F, (par3 + 0) * 0.0078125F).endVertex();
        var9.draw();
    }

    abstract class Stats extends GuiSlot {
        protected int field_148218_l = -1;
        protected List<StatCrafting> statsHolder;
        protected Comparator<StatCrafting> statSorter;
        protected int field_148217_o = -1;
        protected int field_148215_p;

        protected Stats(Minecraft par1) {
            super(par1, GuiStats.this.width, GuiStats.this.height, 32, GuiStats.this.height - 64, 20);
            this.setShowSelectionBox(false);
            this.setHasListHeader(true, 20);
        }

        @Override
        protected void elementClicked(int par0, boolean par1, int par2, int par3) {
        }

        @Override
        protected boolean isSelected(int par0) {
            return false;
        }

        @Override
        protected void drawBackground() {
            GuiStats.this.drawDefaultBackground();
        }

        @Override
        protected void drawListHeader(int par0, int par1, Tessellator par2) {
            if (!Mouse.isButtonDown(0)) {
                this.field_148218_l = -1;
            }

            if (this.field_148218_l == 0) {
                GuiStats.this.drawSprite(par0 + 115 - 18, par1 + 1, 0, 0);
            } else {
                GuiStats.this.drawSprite(par0 + 115 - 18, par1 + 1, 0, 18);
            }

            if (this.field_148218_l == 1) {
                GuiStats.this.drawSprite(par0 + 165 - 18, par1 + 1, 0, 0);
            } else {
                GuiStats.this.drawSprite(par0 + 165 - 18, par1 + 1, 0, 18);
            }

            if (this.field_148218_l == 2) {
                GuiStats.this.drawSprite(par0 + 215 - 18, par1 + 1, 0, 0);
            } else {
                GuiStats.this.drawSprite(par0 + 215 - 18, par1 + 1, 0, 18);
            }

            if (this.field_148217_o != -1) {
                short var4 = 79;
                byte var5 = 18;
                if (this.field_148217_o == 1) {
                    var4 = 129;
                } else if (this.field_148217_o == 2) {
                    var4 = 179;
                }

                if (this.field_148215_p == 1) {
                    var5 = 36;
                }

                GuiStats.this.drawSprite(par0 + var4, par1 + 1, var5, 0);
            }
        }

        @Override
        protected void func_148132_a(int par0, int par1) {
            this.field_148218_l = -1;
            if (par0 >= 79 && par0 < 115) {
                this.field_148218_l = 0;
            } else if (par0 >= 129 && par0 < 165) {
                this.field_148218_l = 1;
            } else if (par0 >= 179 && par0 < 215) {
                this.field_148218_l = 2;
            }

            if (this.field_148218_l >= 0) {
                this.func_148212_h(this.field_148218_l);
                this.mc
                    .getSoundHandler()
                    .playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
            }
        }

        @Override
        protected final int getSize() {
            return this.statsHolder.size();
        }

        protected final StatCrafting func_148211_c(int par0) {
            return this.statsHolder.get(par0);
        }

        protected abstract String func_148210_b(int par0);

        protected void func_148209_a(StatBase par0, int par1, int par2, boolean par3) {
            if (par0 != null) {
                String var5 = par0.format(GuiStats.this.field_146546_t.readStat(par0));
                GuiStats.this.drawString(
                    GuiStats.this.fontRendererObj,
                    var5,
                    (int)(par1 - GuiStats.this.fontRendererObj.getStringWidth(var5)),
                    par2 + 5,
                    par3 ? 16777215 : 9474192
                );
            } else {
                String var6 = "-";
                GuiStats.this.drawString(
                    GuiStats.this.fontRendererObj,
                    var6,
                    (int)(par1 - GuiStats.this.fontRendererObj.getStringWidth(var6)),
                    par2 + 5,
                    par3 ? 16777215 : 9474192
                );
            }
        }

        @Override
        protected void func_148142_b(int par0, int par1) {
            if (par1 >= this.top && par1 <= this.bottom) {
                int var3 = this.getSlotIndexFromScreenCoords(par0, par1);
                int var4 = this.width / 2 - 92 - 16;
                if (var3 >= 0) {
                    if (par0 < var4 + 40 || par0 > var4 + 40 + 20) {
                        return;
                    }

                    StatCrafting var11 = this.func_148211_c(var3);
                    this.func_148213_a(var11, par0, par1);
                } else {
                    String var5 = "";
                    if (par0 >= var4 + 115 - 18 && par0 <= var4 + 115) {
                        var5 = this.func_148210_b(0);
                    } else if (par0 >= var4 + 165 - 18 && par0 <= var4 + 165) {
                        var5 = this.func_148210_b(1);
                    } else {
                        if (par0 < var4 + 215 - 18 || par0 > var4 + 215) {
                            return;
                        }

                        var5 = this.func_148210_b(2);
                    }

                    var5 = ("" + I18n.format(var5)).trim();
                    if (var5.length() > 0) {
                        int var6 = par0 + 12;
                        int var7 = par1 - 12;
                        int var8 = (int)GuiStats.this.fontRendererObj.getStringWidth(var5);
                        Gui.drawGradientRect(
                            var6 - 3, var7 - 3, var6 + var8 + 3, var7 + 8 + 3, -1073741824, -1073741824
                        );
                        GuiStats.this.fontRendererObj.drawStringWithShadow(var5, var6, var7, -1);
                    }
                }
            }
        }

        protected void func_148213_a(StatCrafting par0, int par1, int par2) {
            if (par0 != null) {
                Item var4 = par0.func_150959_a();
                ItemStack var5 = new ItemStack(var4);
                String var6 = var5.getUnlocalizedName();
                String var7 = ("" + I18n.format(var6 + ".name")).trim();
                if (var7.length() > 0) {
                    int var8 = par1 + 12;
                    int var9 = par2 - 12;
                    int var10 = (int)GuiStats.this.fontRendererObj.getStringWidth(var7);
                    GuiStats.drawGradientRect(
                        var8 - 3, var9 - 3, var8 + var10 + 3, var9 + 8 + 3, -1073741824, -1073741824
                    );
                    GuiStats.this.fontRendererObj.drawStringWithShadow(var7, var8, var9, -1);
                }
            }
        }

        protected void func_148212_h(int par0) {
            if (par0 != this.field_148217_o) {
                this.field_148217_o = par0;
                this.field_148215_p = -1;
            } else if (this.field_148215_p == -1) {
                this.field_148215_p = 1;
            } else {
                this.field_148217_o = -1;
                this.field_148215_p = 0;
            }

            Collections.sort(this.statsHolder, this.statSorter);
        }
    }

    class StatsBlock extends GuiStats.Stats {
        public StatsBlock(Minecraft par1) {
            super(par1);
            this.statsHolder = Lists.newArrayList();

            for (StatCrafting var4 : StatList.objectMineStats) {
                boolean var5 = false;
                int var6 = Item.getIdFromItem(var4.func_150959_a());
                if (GuiStats.this.field_146546_t.readStat(var4) > 0) {
                    var5 = true;
                } else if (StatList.objectUseStats[var6] != null
                    && GuiStats.this.field_146546_t.readStat(StatList.objectUseStats[var6]) > 0) {
                    var5 = true;
                } else if (StatList.objectCraftStats[var6] != null
                    && GuiStats.this.field_146546_t.readStat(StatList.objectCraftStats[var6]) > 0) {
                    var5 = true;
                }

                if (var5) {
                    this.statsHolder.add(var4);
                }
            }

            this.statSorter = new Comparator<StatCrafting>() {
                public int compare(StatCrafting par0, StatCrafting par1x) {
                    int var3 = Item.getIdFromItem(par0.func_150959_a());
                    int var4 = Item.getIdFromItem(par1x.func_150959_a());
                    StatBase var5 = null;
                    StatBase var6 = null;
                    if (StatsBlock.this.field_148217_o == 2) {
                        var5 = StatList.mineBlockStatArray[var3];
                        var6 = StatList.mineBlockStatArray[var4];
                    } else if (StatsBlock.this.field_148217_o == 0) {
                        var5 = StatList.objectCraftStats[var3];
                        var6 = StatList.objectCraftStats[var4];
                    } else if (StatsBlock.this.field_148217_o == 1) {
                        var5 = StatList.objectUseStats[var3];
                        var6 = StatList.objectUseStats[var4];
                    }

                    if (var5 != null || var6 != null) {
                        if (var5 == null) {
                            return 1;
                        }

                        if (var6 == null) {
                            return -1;
                        }

                        int var7 = GuiStats.this.field_146546_t.readStat(var5);
                        int var8 = GuiStats.this.field_146546_t.readStat(var6);
                        if (var7 != var8) {
                            return (var7 - var8) * StatsBlock.this.field_148215_p;
                        }
                    }

                    return var3 - var4;
                }
            };
        }

        @Override
        protected void drawListHeader(int par0, int par1, Tessellator par2) {
            super.drawListHeader(par0, par1, par2);
            if (this.field_148218_l == 0) {
                GuiStats.this.drawSprite(par0 + 115 - 18 + 1, par1 + 1 + 1, 18, 18);
            } else {
                GuiStats.this.drawSprite(par0 + 115 - 18, par1 + 1, 18, 18);
            }

            if (this.field_148218_l == 1) {
                GuiStats.this.drawSprite(par0 + 165 - 18 + 1, par1 + 1 + 1, 36, 18);
            } else {
                GuiStats.this.drawSprite(par0 + 165 - 18, par1 + 1, 36, 18);
            }

            if (this.field_148218_l == 2) {
                GuiStats.this.drawSprite(par0 + 215 - 18 + 1, par1 + 1 + 1, 54, 18);
            } else {
                GuiStats.this.drawSprite(par0 + 215 - 18, par1 + 1, 54, 18);
            }
        }

        @Override
        protected void drawSlot(int par0, int par1, int par2, int par3, int par4, int par5) {
            StatCrafting var7 = this.func_148211_c(par0);
            Item var8 = var7.func_150959_a();
            GuiStats.this.drawStatsScreen(par1 + 40, par2, var8);
            int var9 = Item.getIdFromItem(var8);
            this.func_148209_a(StatList.objectCraftStats[var9], par1 + 115, par2, par0 % 2 == 0);
            this.func_148209_a(StatList.objectUseStats[var9], par1 + 165, par2, par0 % 2 == 0);
            this.func_148209_a(var7, par1 + 215, par2, par0 % 2 == 0);
        }

        @Override
        protected String func_148210_b(int par0) {
            return par0 == 0 ? "stat.crafted" : (par0 == 1 ? "stat.used" : "stat.mined");
        }
    }

    class StatsGeneral extends GuiSlot {
        public StatsGeneral(Minecraft par1) {
            super(par1, GuiStats.this.width, GuiStats.this.height, 32, GuiStats.this.height - 64, 10);
            this.setShowSelectionBox(false);
        }

        @Override
        protected int getSize() {
            return StatList.generalStats.size();
        }

        @Override
        protected void elementClicked(int par0, boolean par1, int par2, int par3) {
        }

        @Override
        protected boolean isSelected(int par0) {
            return false;
        }

        @Override
        protected int getContentHeight() {
            return this.getSize() * 10;
        }

        @Override
        protected void drawBackground() {
            GuiStats.this.drawDefaultBackground();
        }

        @Override
        protected void drawSlot(int par0, int par1, int par2, int par3, int par4, int par5) {
            StatBase var7 = StatList.generalStats.get(par0);
            GuiStats.this.drawString(
                GuiStats.this.fontRendererObj,
                var7.getStatName().getUnformattedText(),
                par1 + 2,
                par2 + 1,
                par0 % 2 == 0 ? 16777215 : 9474192
            );
            String var8 = var7.format(GuiStats.this.field_146546_t.readStat(var7));
            GuiStats.this.drawString(
                GuiStats.this.fontRendererObj,
                var8,
                (int)(par1 + 2 + 213 - GuiStats.this.fontRendererObj.getStringWidth(var8)),
                par2 + 1,
                par0 % 2 == 0 ? 16777215 : 9474192
            );
        }
    }

    class StatsItem extends GuiStats.Stats {
        public StatsItem(Minecraft par1) {
            super(par1);
            this.statsHolder = Lists.newArrayList();

            for (StatCrafting var4 : StatList.itemStats) {
                boolean var5 = false;
                int var6 = Item.getIdFromItem(var4.func_150959_a());
                if (GuiStats.this.field_146546_t.readStat(var4) > 0) {
                    var5 = true;
                } else if (StatList.objectBreakStats[var6] != null
                    && GuiStats.this.field_146546_t.readStat(StatList.objectBreakStats[var6]) > 0) {
                    var5 = true;
                } else if (StatList.objectCraftStats[var6] != null
                    && GuiStats.this.field_146546_t.readStat(StatList.objectCraftStats[var6]) > 0) {
                    var5 = true;
                }

                if (var5) {
                    this.statsHolder.add(var4);
                }
            }

            this.statSorter = new Comparator<StatCrafting>() {
                public int compare(StatCrafting par0, StatCrafting par1x) {
                    int var3 = Item.getIdFromItem(par0.func_150959_a());
                    int var4 = Item.getIdFromItem(par1x.func_150959_a());
                    StatBase var5 = null;
                    StatBase var6 = null;
                    if (StatsItem.this.field_148217_o == 0) {
                        var5 = StatList.objectBreakStats[var3];
                        var6 = StatList.objectBreakStats[var4];
                    } else if (StatsItem.this.field_148217_o == 1) {
                        var5 = StatList.objectCraftStats[var3];
                        var6 = StatList.objectCraftStats[var4];
                    } else if (StatsItem.this.field_148217_o == 2) {
                        var5 = StatList.objectUseStats[var3];
                        var6 = StatList.objectUseStats[var4];
                    }

                    if (var5 != null || var6 != null) {
                        if (var5 == null) {
                            return 1;
                        }

                        if (var6 == null) {
                            return -1;
                        }

                        int var7 = GuiStats.this.field_146546_t.readStat(var5);
                        int var8 = GuiStats.this.field_146546_t.readStat(var6);
                        if (var7 != var8) {
                            return (var7 - var8) * StatsItem.this.field_148215_p;
                        }
                    }

                    return var3 - var4;
                }
            };
        }

        @Override
        protected void drawListHeader(int par0, int par1, Tessellator par2) {
            super.drawListHeader(par0, par1, par2);
            if (this.field_148218_l == 0) {
                GuiStats.this.drawSprite(par0 + 115 - 18 + 1, par1 + 1 + 1, 72, 18);
            } else {
                GuiStats.this.drawSprite(par0 + 115 - 18, par1 + 1, 72, 18);
            }

            if (this.field_148218_l == 1) {
                GuiStats.this.drawSprite(par0 + 165 - 18 + 1, par1 + 1 + 1, 18, 18);
            } else {
                GuiStats.this.drawSprite(par0 + 165 - 18, par1 + 1, 18, 18);
            }

            if (this.field_148218_l == 2) {
                GuiStats.this.drawSprite(par0 + 215 - 18 + 1, par1 + 1 + 1, 36, 18);
            } else {
                GuiStats.this.drawSprite(par0 + 215 - 18, par1 + 1, 36, 18);
            }
        }

        @Override
        protected void drawSlot(int par0, int par1, int par2, int par3, int par4, int par5) {
            StatCrafting var7 = this.func_148211_c(par0);
            Item var8 = var7.func_150959_a();
            GuiStats.this.drawStatsScreen(par1 + 40, par2, var8);
            int var9 = Item.getIdFromItem(var8);
            this.func_148209_a(StatList.objectBreakStats[var9], par1 + 115, par2, par0 % 2 == 0);
            this.func_148209_a(StatList.objectCraftStats[var9], par1 + 165, par2, par0 % 2 == 0);
            this.func_148209_a(var7, par1 + 215, par2, par0 % 2 == 0);
        }

        @Override
        protected String func_148210_b(int par0) {
            return par0 == 1 ? "stat.crafted" : (par0 == 2 ? "stat.used" : "stat.depleted");
        }
    }

    class StatsMobsList extends GuiSlot {
        private final List<EntityList.EntityEggInfo> field_148222_l = Lists.newArrayList();

        public StatsMobsList(Minecraft par1) {
            super(
                par1,
                GuiStats.this.width,
                GuiStats.this.height,
                32,
                GuiStats.this.height - 64,
                GuiStats.this.fontRendererObj.FONT_HEIGHT * 4
            );
            this.setShowSelectionBox(false);

            for (EntityList.EntityEggInfo var4 : EntityList.entityEggs.values()) {
                if (GuiStats.this.field_146546_t.readStat(var4.field_151512_d) > 0
                    || GuiStats.this.field_146546_t.readStat(var4.field_151513_e) > 0) {
                    this.field_148222_l.add(var4);
                }
            }
        }

        @Override
        protected int getSize() {
            return this.field_148222_l.size();
        }

        @Override
        protected void elementClicked(int par0, boolean par1, int par2, int par3) {
        }

        @Override
        protected boolean isSelected(int par0) {
            return false;
        }

        @Override
        protected int getContentHeight() {
            return this.getSize() * GuiStats.this.fontRendererObj.FONT_HEIGHT * 4;
        }

        @Override
        protected void drawBackground() {
            GuiStats.this.drawDefaultBackground();
        }

        @Override
        protected void drawSlot(int par0, int par1, int par2, int par3, int par4, int par5) {
            EntityList.EntityEggInfo var7 = this.field_148222_l.get(par0);
            String var8 = I18n.format("entity." + EntityList.getStringFromID(var7.spawnedID) + ".name");
            int var9 = GuiStats.this.field_146546_t.readStat(var7.field_151512_d);
            int var10 = GuiStats.this.field_146546_t.readStat(var7.field_151513_e);
            String var11 = I18n.format("stat.entityKills", var9, var8);
            String var12 = I18n.format("stat.entityKilledBy", var8, var10);
            if (var9 == 0) {
                var11 = I18n.format("stat.entityKills.none", var8);
            }

            if (var10 == 0) {
                var12 = I18n.format("stat.entityKilledBy.none", var8);
            }

            GuiStats.this.drawString(GuiStats.this.fontRendererObj, var8, par1 + 2 - 10, par2 + 1, 16777215);
            GuiStats.this.drawString(
                GuiStats.this.fontRendererObj,
                var11,
                par1 + 2,
                par2 + 1 + GuiStats.this.fontRendererObj.FONT_HEIGHT,
                var9 == 0 ? 6316128 : 9474192
            );
            GuiStats.this.drawString(
                GuiStats.this.fontRendererObj,
                var12,
                par1 + 2,
                par2 + 1 + GuiStats.this.fontRendererObj.FONT_HEIGHT * 2,
                var10 == 0 ? 6316128 : 9474192
            );
        }
    }
}
