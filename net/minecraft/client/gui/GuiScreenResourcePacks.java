package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.ResourcePackListEntry;
import net.minecraft.client.resources.ResourcePackListEntryDefault;
import net.minecraft.client.resources.ResourcePackListEntryFound;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.util.Util;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjglx.Sys;

public class GuiScreenResourcePacks extends GuiScreen {
    private static final Logger logger = LogManager.getLogger();
    private final GuiScreen parentScreen;
    private List<ResourcePackListEntry> availableResourcePacks;
    private List<ResourcePackListEntry> selectedResourcePacks;
    private GuiResourcePackAvailable availableResourcePacksList;
    private GuiResourcePackSelected selectedResourcePacksList;
    private boolean changed = false;

    public GuiScreenResourcePacks(GuiScreen par0) {
        this.parentScreen = par0;
    }

    @Override
    public void initGui() {
        this.buttonList
            .add(new GuiOptionButton(2, this.width / 2 - 154, this.height - 48, I18n.format("resourcePack.openFolder")));
        this.buttonList.add(new GuiOptionButton(1, this.width / 2 + 4, this.height - 48, I18n.format("gui.done")));
        if (!this.changed) {
            this.availableResourcePacks = Lists.newArrayList();
            this.selectedResourcePacks = Lists.newArrayList();
            ResourcePackRepository var1 = this.mc2.getResourcePackRepository();
            var1.updateRepositoryEntriesAll();
            ArrayList var2 = Lists.newArrayList(var1.getRepositoryEntriesAll());
            var2.removeAll(var1.getRepositoryEntries());

            for (ResourcePackRepository.Entry var4 : var2) {
                this.availableResourcePacks.add(new ResourcePackListEntryFound(this, var4));
            }

            for (ResourcePackRepository.Entry var6 : Lists.reverse(var1.getRepositoryEntries())) {
                this.selectedResourcePacks.add(new ResourcePackListEntryFound(this, var6));
            }

            this.selectedResourcePacks.add(new ResourcePackListEntryDefault(this));
        }

        this.availableResourcePacksList = new GuiResourcePackAvailable(
            this.mc2, 200, this.height, this.availableResourcePacks
        );
        this.availableResourcePacksList.setSlotXBoundsFromLeft(this.width / 2 - 4 - 200);
        this.availableResourcePacksList.registerScrollButtons(7, 8);
        this.selectedResourcePacksList = new GuiResourcePackSelected(
            this.mc2, 200, this.height, this.selectedResourcePacks
        );
        this.selectedResourcePacksList.setSlotXBoundsFromLeft(this.width / 2 + 4);
        this.selectedResourcePacksList.registerScrollButtons(7, 8);
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        this.selectedResourcePacksList.handleMouseInput();
        this.availableResourcePacksList.handleMouseInput();
    }

    public boolean hasResourcePackEntry(ResourcePackListEntry par0) {
        return this.selectedResourcePacks.contains(par0);
    }

    public List<ResourcePackListEntry> getListContaining(ResourcePackListEntry par0) {
        return this.hasResourcePackEntry(par0) ? this.selectedResourcePacks : this.availableResourcePacks;
    }

    public List<ResourcePackListEntry> getAvailableResourcePacks() {
        return this.availableResourcePacks;
    }

    public List<ResourcePackListEntry> getSelectedResourcePacks() {
        return this.selectedResourcePacks;
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id == 2) {
                File var2 = this.mc2.getResourcePackRepository().getDirResourcepacks();
                String var3 = var2.getAbsolutePath();
                if (Util.getOSType() == Util.EnumOS.OSX) {
                    try {
                        logger.info(var3);
                        Runtime.getRuntime().exec(new String[]{"/usr/bin/open", var3});
                        return;
                    } catch (IOException var9) {
                        logger.error("Couldn't open file", var9);
                    }
                } else if (Util.getOSType() == Util.EnumOS.WINDOWS) {
                    String var4 = String.format("cmd.exe /C start \"Open file\" \"%s\"", var3);

                    try {
                        Runtime.getRuntime().exec(var4);
                        return;
                    } catch (IOException var8) {
                        logger.error("Couldn't open file", var8);
                    }
                }

                boolean var13 = false;

                try {
                    Class var5 = Class.forName("java.tenacity.awt.Desktop");
                    Object var6 = var5.getMethod("getDesktop").invoke(null);
                    var5.getMethod("browse", URI.class).invoke(var6, var2.toURI());
                } catch (Throwable var7) {
                    logger.error("Couldn't open link", var7);
                    var13 = true;
                }

                if (var13) {
                    logger.info("Opening via system class!");
                    Sys.openURL("file://" + var3);
                }
            } else if (par0.id == 1) {
                if (this.changed) {
                    ArrayList var10 = Lists.newArrayList();

                    for (ResourcePackListEntry var14 : this.selectedResourcePacks) {
                        if (var14 instanceof ResourcePackListEntryFound) {
                            var10.add(((ResourcePackListEntryFound)var14).func_148318_i());
                        }
                    }

                    Collections.reverse(var10);
                    this.mc2.getResourcePackRepository().setRepositories(var10);
                    this.mc2.gameSettings.resourcePacks.clear();
                    this.mc2.gameSettings.incompatibleResourcePacks.clear();

                    for (ResourcePackRepository.Entry var15 : var10) {
                        this.mc2.gameSettings.resourcePacks.add(var15.getResourcePackName());
                        if (var15.func_183027_f() != 1) {
                            this.mc2.gameSettings.incompatibleResourcePacks.add(var15.getResourcePackName());
                        }
                    }

                    this.mc2.gameSettings.saveOptions();
                    this.mc2.refreshResources();
                }

                this.mc2.displayGuiScreen(this.parentScreen);
            }
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        super.mouseClicked(par0, par1, par2);
        this.availableResourcePacksList.mouseClicked(par0, par1, par2);
        this.selectedResourcePacksList.mouseClicked(par0, par1, par2);
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        super.mouseReleased(par0, par1, par2);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawBackground(0);
        this.availableResourcePacksList.drawScreen(par0, par1, par2);
        this.selectedResourcePacksList.drawScreen(par0, par1, par2);
        this.drawCenteredString(this.fontRendererObj, I18n.format("resourcePack.title"), this.width / 2, 16, 16777215);
        this.drawCenteredString(
            this.fontRendererObj,
            I18n.format("resourcePack.folderInfo"),
            this.width / 2 - 77,
            this.height - 26,
            8421504
        );
        super.drawScreen(par0, par1, par2);
    }

    public void markChanged() {
        this.changed = true;
    }
}
