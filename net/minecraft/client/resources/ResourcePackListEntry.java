package net.minecraft.client.resources;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiListExtended;
import net.minecraft.client.gui.GuiScreenResourcePacks;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;

public abstract class ResourcePackListEntry implements GuiListExtended.IGuiListEntry {
    private static final ResourceLocation RESOURCE_PACKS_TEXTURE = new ResourceLocation(
        "textures/gui/resource_packs.png"
    );
    private static final IChatComponent field_183020_d = new ChatComponentTranslation("resourcePack.incompatible");
    private static final IChatComponent field_183021_e = new ChatComponentTranslation("resourcePack.incompatible.old");
    private static final IChatComponent field_183022_f = new ChatComponentTranslation("resourcePack.incompatible.new");
    protected final Minecraft mc;
    protected final GuiScreenResourcePacks resourcePacksGUI;

    public ResourcePackListEntry(GuiScreenResourcePacks par0) {
        this.resourcePacksGUI = par0;
        this.mc = Minecraft.getMinecraft();
    }

    @Override
    public void drawEntry(int par0, int par1, int par2, int par3, int par4, int par5, int par6, boolean par7) {
        int var9 = this.func_183019_a();
        if (var9 != 1) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            Gui.drawRect(par1 - 1, par2 - 1, par1 + par3 - 9, par2 + par4 + 1, -8978432);
        }

        this.func_148313_c();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        Gui.drawModalRectWithCustomSizedTexture(par1, par2, 0.0F, 0.0F, 32.0F, 32.0F, 32.0F, 32.0F);
        String var10 = this.func_148312_b();
        String var11 = this.func_148311_a();
        if ((this.mc.gameSettings.touchscreen || par7) && this.func_148310_d()) {
            this.mc.getTextureManager().bindTexture(RESOURCE_PACKS_TEXTURE);
            Gui.drawRect(par1, par2, par1 + 32, par2 + 32, -1601138544);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            int var12 = par5 - par1;
            int var13 = par6 - par2;
            if (var9 < 1) {
                var10 = field_183020_d.getFormattedText();
                var11 = field_183021_e.getFormattedText();
            } else if (var9 > 1) {
                var10 = field_183020_d.getFormattedText();
                var11 = field_183022_f.getFormattedText();
            }

            if (this.func_148309_e()) {
                if (var12 < 32) {
                    Gui.drawModalRectWithCustomSizedTexture(par1, par2, 0.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
                } else {
                    Gui.drawModalRectWithCustomSizedTexture(par1, par2, 0.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
                }
            } else {
                if (this.func_148308_f()) {
                    if (var12 < 16) {
                        Gui.drawModalRectWithCustomSizedTexture(par1, par2, 32.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
                    } else {
                        Gui.drawModalRectWithCustomSizedTexture(par1, par2, 32.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
                    }
                }

                if (this.func_148314_g()) {
                    if (var12 < 32 && var12 > 16 && var13 < 16) {
                        Gui.drawModalRectWithCustomSizedTexture(par1, par2, 96.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
                    } else {
                        Gui.drawModalRectWithCustomSizedTexture(par1, par2, 96.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
                    }
                }

                if (this.func_148307_h()) {
                    if (var12 < 32 && var12 > 16 && var13 > 16) {
                        Gui.drawModalRectWithCustomSizedTexture(par1, par2, 64.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
                    } else {
                        Gui.drawModalRectWithCustomSizedTexture(par1, par2, 64.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
                    }
                }
            }
        }

        int var15 = (int)this.mc.fontRendererObj.getStringWidth(var10);
        if (var15 > 157) {
            var10 = this.mc
                    .fontRendererObj
                    .trimStringToWidth(var10, (int)(157.0F - this.mc.fontRendererObj.getStringWidth("...")))
                + "...";
        }

        this.mc.fontRendererObj.drawStringWithShadow(var10, par1 + 32 + 2, par2 + 1, 16777215);
        List var16 = this.mc.fontRendererObj.listFormattedStringToWidth(var11, 157);

        for (int var14 = 0; var14 < 2 && var14 < var16.size(); var14++) {
            this.mc
                .fontRendererObj
                .drawStringWithShadow((String)var16.get(var14), par1 + 32 + 2, par2 + 12 + 10 * var14, 8421504);
        }
    }

    protected abstract int func_183019_a();

    protected abstract String func_148311_a();

    protected abstract String func_148312_b();

    protected abstract void func_148313_c();

    protected boolean func_148310_d() {
        return true;
    }

    protected boolean func_148309_e() {
        return !this.resourcePacksGUI.hasResourcePackEntry(this);
    }

    protected boolean func_148308_f() {
        return this.resourcePacksGUI.hasResourcePackEntry(this);
    }

    protected boolean func_148314_g() {
        List var1 = this.resourcePacksGUI.getListContaining(this);
        int var2 = var1.indexOf(this);
        return var2 > 0 && ((ResourcePackListEntry)var1.get(var2 - 1)).func_148310_d();
    }

    protected boolean func_148307_h() {
        List var1 = this.resourcePacksGUI.getListContaining(this);
        int var2 = var1.indexOf(this);
        return var2 >= 0 && var2 < var1.size() - 1 && ((ResourcePackListEntry)var1.get(var2 + 1)).func_148310_d();
    }

    @Override
    public boolean mousePressed(int par0, int par1, int par2, int par3, int par4, int par5) {
        if (this.func_148310_d() && par4 <= 32) {
            if (this.func_148309_e()) {
                this.resourcePacksGUI.markChanged();
                int var11 = this.func_183019_a();
                if (var11 != 1) {
                    String var13 = I18n.format("resourcePack.incompatible.confirm.title");
                    String var9 = I18n.format("resourcePack.incompatible.confirm." + (var11 > 1 ? "new" : "old"));
                    this.mc
                        .displayGuiScreen(
                            new GuiYesNo(
                                new GuiYesNoCallback() {
                                    @Override
                                    public void confirmClicked(boolean par0, int par1x) {
                                        List var3 = ResourcePackListEntry.this.resourcePacksGUI
                                            .getListContaining(ResourcePackListEntry.this);
                                        ResourcePackListEntry.this.mc
                                            .displayGuiScreen(ResourcePackListEntry.this.resourcePacksGUI);
                                        if (par0) {
                                            var3.remove(ResourcePackListEntry.this);
                                            ResourcePackListEntry.this.resourcePacksGUI
                                                .getSelectedResourcePacks()
                                                .add(0, ResourcePackListEntry.this);
                                        }
                                    }
                                },
                                var13,
                                var9,
                                0
                            )
                        );
                } else {
                    this.resourcePacksGUI.getListContaining(this).remove(this);
                    this.resourcePacksGUI.getSelectedResourcePacks().add(0, this);
                }

                return true;
            }

            if (par4 < 16 && this.func_148308_f()) {
                this.resourcePacksGUI.getListContaining(this).remove(this);
                this.resourcePacksGUI.getAvailableResourcePacks().add(0, this);
                this.resourcePacksGUI.markChanged();
                return true;
            }

            if (par4 > 16 && par5 < 16 && this.func_148314_g()) {
                List var10 = this.resourcePacksGUI.getListContaining(this);
                int var12 = var10.indexOf(this);
                var10.remove(this);
                var10.add(var12 - 1, this);
                this.resourcePacksGUI.markChanged();
                return true;
            }

            if (par4 > 16 && par5 > 16 && this.func_148307_h()) {
                List var7 = this.resourcePacksGUI.getListContaining(this);
                int var8 = var7.indexOf(this);
                var7.remove(this);
                var7.add(var8 + 1, this);
                this.resourcePacksGUI.markChanged();
                return true;
            }
        }

        return false;
    }

    @Override
    public void setSelected(int par0, int par1, int par2) {
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2, int par3, int par4, int par5) {
    }
}
