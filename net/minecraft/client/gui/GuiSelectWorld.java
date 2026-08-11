package net.minecraft.client.gui;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.SaveFormatComparator;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiSelectWorld extends GuiScreen implements GuiYesNoCallback {
    private static final Logger logger = LogManager.getLogger();
    private final DateFormat field_146633_h = new SimpleDateFormat();
    protected GuiScreen parentScreen;
    protected String screenTitle = "Select world";
    private boolean field_146634_i;
    private int selectedIndex;
    private java.util.List<SaveFormatComparator> field_146639_s;
    private GuiSelectWorld.List availableWorlds;
    private String field_146637_u;
    private String field_146636_v;
    private String[] field_146635_w = new String[4];
    private boolean confirmingDelete;
    private GuiButton deleteButton;
    private GuiButton selectButton;
    private GuiButton renameButton;
    private GuiButton recreateButton;

    public GuiSelectWorld(GuiScreen par0) {
        this.parentScreen = par0;
    }

    @Override
    public void initGui() {
        this.screenTitle = I18n.format("selectWorld.title");

        try {
            this.loadLevelList();
        } catch (AnvilConverterException var2) {
            logger.error("Couldn't load level list", var2);
            this.mc2.displayGuiScreen(new GuiErrorScreen("Unable to load worlds", var2.getMessage()));
            return;
        }

        this.field_146637_u = I18n.format("selectWorld.world");
        this.field_146636_v = I18n.format("selectWorld.conversion");
        this.field_146635_w[WorldSettings.GameType.SURVIVAL.getID()] = I18n.format("gameMode.survival");
        this.field_146635_w[WorldSettings.GameType.CREATIVE.getID()] = I18n.format("gameMode.creative");
        this.field_146635_w[WorldSettings.GameType.ADVENTURE.getID()] = I18n.format("gameMode.adventure");
        this.field_146635_w[WorldSettings.GameType.SPECTATOR.getID()] = I18n.format("gameMode.spectator");
        this.availableWorlds = new GuiSelectWorld.List(this.mc2);
        this.availableWorlds.registerScrollButtons(4, 5);
        this.addWorldSelectionButtons();
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        this.availableWorlds.handleMouseInput();
    }

    private void loadLevelList() throws AnvilConverterException {
        ISaveFormat var1 = this.mc2.getSaveLoader();
        this.field_146639_s = var1.getSaveList();
        Collections.sort(this.field_146639_s);
        this.selectedIndex = -1;
    }

    protected String func_146621_a(int par0) {
        return this.field_146639_s.get(par0).getFileName();
    }

    protected String func_146614_d(int par0) {
        String var2 = this.field_146639_s.get(par0).getDisplayName();
        if (StringUtils.isEmpty(var2)) {
            var2 = I18n.format("selectWorld.world") + " " + (par0 + 1);
        }

        return var2;
    }

    public void addWorldSelectionButtons() {
        this.buttonList
            .add(
                this.selectButton = new GuiButton(
                    1, this.width / 2 - 154, this.height - 52, 150, 20, I18n.format("selectWorld.select")
                )
            );
        this.buttonList
            .add(new GuiButton(3, this.width / 2 + 4, this.height - 52, 150, 20, I18n.format("selectWorld.create")));
        this.buttonList
            .add(
                this.renameButton = new GuiButton(
                    6, this.width / 2 - 154, this.height - 28, 72, 20, I18n.format("selectWorld.rename")
                )
            );
        this.buttonList
            .add(
                this.deleteButton = new GuiButton(
                    2, this.width / 2 - 76, this.height - 28, 72, 20, I18n.format("selectWorld.delete")
                )
            );
        this.buttonList
            .add(
                this.recreateButton = new GuiButton(
                    7, this.width / 2 + 4, this.height - 28, 72, 20, I18n.format("selectWorld.recreate")
                )
            );
        this.buttonList.add(new GuiButton(0, this.width / 2 + 82, this.height - 28, 72, 20, I18n.format("gui.cancel")));
        this.selectButton.enabled = false;
        this.deleteButton.enabled = false;
        this.renameButton.enabled = false;
        this.recreateButton.enabled = false;
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id == 2) {
                String var2 = this.func_146614_d(this.selectedIndex);
                if (var2 != null) {
                    this.confirmingDelete = true;
                    GuiYesNo var3 = makeDeleteWorldYesNo(this, var2, this.selectedIndex);
                    this.mc2.displayGuiScreen(var3);
                }
            } else if (par0.id == 1) {
                this.func_146615_e(this.selectedIndex);
            } else if (par0.id == 3) {
                this.mc2.displayGuiScreen(new GuiCreateWorld(this));
            } else if (par0.id == 6) {
                this.mc2.displayGuiScreen(new GuiRenameWorld(this, this.func_146621_a(this.selectedIndex)));
            } else if (par0.id == 0) {
                this.mc2.displayGuiScreen(this.parentScreen);
            } else if (par0.id == 7) {
                GuiCreateWorld var5 = new GuiCreateWorld(this);
                ISaveHandler var6 = this.mc2
                    .getSaveLoader()
                    .getSaveLoader(this.func_146621_a(this.selectedIndex), false);
                WorldInfo var4 = var6.loadWorldInfo();
                var6.flush();
                var5.recreateFromExistingWorld(var4);
                this.mc2.displayGuiScreen(var5);
            } else {
                this.availableWorlds.actionPerformed(par0);
            }
        }
    }

    public void func_146615_e(int par0) {
        this.mc2.displayGuiScreen((GuiScreen)null);
        if (!this.field_146634_i) {
            this.field_146634_i = true;
            String var2 = this.func_146621_a(par0);
            if (var2 == null) {
                var2 = "World" + par0;
            }

            String var3 = this.func_146614_d(par0);
            if (var3 == null) {
                var3 = "World" + par0;
            }

            if (this.mc2.getSaveLoader().canLoadWorld(var2)) {
                this.mc2.launchIntegratedServer(var2, var3, (WorldSettings)null);
            }
        }
    }

    @Override
    public void confirmClicked(boolean par0, int par1) {
        if (this.confirmingDelete) {
            this.confirmingDelete = false;
            if (par0) {
                ISaveFormat var3 = this.mc2.getSaveLoader();
                var3.flushCache();
                var3.deleteWorldDirectory(this.func_146621_a(par1));

                try {
                    this.loadLevelList();
                } catch (AnvilConverterException var5) {
                    logger.error("Couldn't load level list", var5);
                }
            }

            this.mc2.displayGuiScreen(this);
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.availableWorlds.drawScreen(par0, par1, par2);
        this.drawCenteredString(this.fontRendererObj, this.screenTitle, this.width / 2, 20, 16777215);
        super.drawScreen(par0, par1, par2);
    }

    public static GuiYesNo makeDeleteWorldYesNo(GuiYesNoCallback par0, String par1, int par2) {
        String var3 = I18n.format("selectWorld.deleteQuestion");
        String var4 = "'" + par1 + "' " + I18n.format("selectWorld.deleteWarning");
        String var5 = I18n.format("selectWorld.deleteButton");
        String var6 = I18n.format("gui.cancel");
        return new GuiYesNo(par0, var3, var4, var5, var6, par2);
    }

    class List extends GuiSlot {
        public List(Minecraft par1) {
            super(par1, GuiSelectWorld.this.width, GuiSelectWorld.this.height, 32, GuiSelectWorld.this.height - 64, 36);
        }

        @Override
        protected int getSize() {
            return GuiSelectWorld.this.field_146639_s.size();
        }

        @Override
        protected void elementClicked(int par0, boolean par1, int par2, int par3) {
            GuiSelectWorld.this.selectedIndex = par0;
            boolean var5 = GuiSelectWorld.this.selectedIndex >= 0 && GuiSelectWorld.this.selectedIndex < this.getSize();
            GuiSelectWorld.this.selectButton.enabled = var5;
            GuiSelectWorld.this.deleteButton.enabled = var5;
            GuiSelectWorld.this.renameButton.enabled = var5;
            GuiSelectWorld.this.recreateButton.enabled = var5;
            if (par1 && var5) {
                GuiSelectWorld.this.func_146615_e(par0);
            }
        }

        @Override
        protected boolean isSelected(int par0) {
            return par0 == GuiSelectWorld.this.selectedIndex;
        }

        @Override
        protected int getContentHeight() {
            return GuiSelectWorld.this.field_146639_s.size() * 36;
        }

        @Override
        protected void drawBackground() {
            GuiSelectWorld.this.drawDefaultBackground();
        }

        @Override
        protected void drawSlot(int par0, int par1, int par2, int par3, int par4, int par5) {
            SaveFormatComparator var7 = GuiSelectWorld.this.field_146639_s.get(par0);
            String var8 = var7.getDisplayName();
            if (StringUtils.isEmpty(var8)) {
                var8 = GuiSelectWorld.this.field_146637_u + " " + (par0 + 1);
            }

            String var9 = var7.getFileName();
            var9 = var9 + " (" + GuiSelectWorld.this.field_146633_h.format(new Date(var7.getLastTimePlayed()));
            var9 = var9 + ")";
            String var10 = "";
            if (var7.requiresConversion()) {
                var10 = GuiSelectWorld.this.field_146636_v + " " + var10;
            } else {
                var10 = GuiSelectWorld.this.field_146635_w[var7.getEnumGameType().getID()];
                if (var7.isHardcoreModeEnabled()) {
                    var10 = EnumChatFormatting.DARK_RED + I18n.format("gameMode.hardcore") + EnumChatFormatting.RESET;
                }

                if (var7.getCheatsEnabled()) {
                    var10 = var10 + ", " + I18n.format("selectWorld.cheats");
                }
            }

            GuiSelectWorld.this.drawString(GuiSelectWorld.this.fontRendererObj, var8, par1 + 2, par2 + 1, 16777215);
            GuiSelectWorld.this.drawString(GuiSelectWorld.this.fontRendererObj, var9, par1 + 2, par2 + 12, 8421504);
            GuiSelectWorld.this.drawString(
                GuiSelectWorld.this.fontRendererObj, var10, par1 + 2, par2 + 12 + 10, 8421504
            );
        }
    }
}
