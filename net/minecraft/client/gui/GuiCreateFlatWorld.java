package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.gen.FlatGeneratorInfo;
import net.minecraft.world.gen.FlatLayerInfo;

public class GuiCreateFlatWorld extends GuiScreen {
    private final GuiCreateWorld createWorldGui;
    private FlatGeneratorInfo theFlatGeneratorInfo = FlatGeneratorInfo.getDefaultFlatGenerator();
    private String flatWorldTitle;
    private String field_146394_i;
    private String field_146391_r;
    private GuiCreateFlatWorld.Details createFlatWorldListSlotGui;
    private GuiButton field_146389_t;
    private GuiButton field_146388_u;
    private GuiButton field_146386_v;

    public GuiCreateFlatWorld(GuiCreateWorld par0, String par1) {
        this.createWorldGui = par0;
        this.func_146383_a(par1);
    }

    public String func_146384_e() {
        return this.theFlatGeneratorInfo.toString();
    }

    public void func_146383_a(String par0) {
        this.theFlatGeneratorInfo = FlatGeneratorInfo.createFlatGeneratorFromString(par0);
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        this.flatWorldTitle = I18n.format("createWorld.customize.flat.title");
        this.field_146394_i = I18n.format("createWorld.customize.flat.tile");
        this.field_146391_r = I18n.format("createWorld.customize.flat.height");
        this.createFlatWorldListSlotGui = new GuiCreateFlatWorld.Details();
        this.buttonList
            .add(
                this.field_146389_t = new GuiButton(
                    2,
                    this.width / 2 - 154,
                    this.height - 52,
                    100,
                    20,
                    I18n.format("createWorld.customize.flat.addLayer") + " (NYI)"
                )
            );
        this.buttonList
            .add(
                this.field_146388_u = new GuiButton(
                    3,
                    this.width / 2 - 50,
                    this.height - 52,
                    100,
                    20,
                    I18n.format("createWorld.customize.flat.editLayer") + " (NYI)"
                )
            );
        this.buttonList
            .add(
                this.field_146386_v = new GuiButton(
                    4,
                    this.width / 2 - 155,
                    this.height - 52,
                    150,
                    20,
                    I18n.format("createWorld.customize.flat.removeLayer")
                )
            );
        this.buttonList.add(new GuiButton(0, this.width / 2 - 155, this.height - 28, 150, 20, I18n.format("gui.done")));
        this.buttonList
            .add(
                new GuiButton(
                    5, this.width / 2 + 5, this.height - 52, 150, 20, I18n.format("createWorld.customize.presets")
                )
            );
        this.buttonList.add(new GuiButton(1, this.width / 2 + 5, this.height - 28, 150, 20, I18n.format("gui.cancel")));
        this.field_146389_t.visible = this.field_146388_u.visible = false;
        this.theFlatGeneratorInfo.func_82645_d();
        this.func_146375_g();
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        this.createFlatWorldListSlotGui.handleMouseInput();
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        int var2 = this.theFlatGeneratorInfo.getFlatLayers().size()
            - this.createFlatWorldListSlotGui.field_148228_k
            - 1;
        if (par0.id == 1) {
            this.mc2.displayGuiScreen(this.createWorldGui);
        } else if (par0.id == 0) {
            this.createWorldGui.chunkProviderSettingsJson = this.func_146384_e();
            this.mc2.displayGuiScreen(this.createWorldGui);
        } else if (par0.id == 5) {
            this.mc2.displayGuiScreen(new GuiFlatPresets(this));
        } else if (par0.id == 4 && this.func_146382_i()) {
            this.theFlatGeneratorInfo.getFlatLayers().remove(var2);
            this.createFlatWorldListSlotGui.field_148228_k = Math.min(
                this.createFlatWorldListSlotGui.field_148228_k, this.theFlatGeneratorInfo.getFlatLayers().size() - 1
            );
        }

        this.theFlatGeneratorInfo.func_82645_d();
        this.func_146375_g();
    }

    public void func_146375_g() {
        boolean var1 = this.func_146382_i();
        this.field_146386_v.enabled = var1;
        this.field_146388_u.enabled = var1;
        this.field_146388_u.enabled = false;
        this.field_146389_t.enabled = false;
    }

    private boolean func_146382_i() {
        return this.createFlatWorldListSlotGui.field_148228_k > -1
            && this.createFlatWorldListSlotGui.field_148228_k < this.theFlatGeneratorInfo.getFlatLayers().size();
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.createFlatWorldListSlotGui.drawScreen(par0, par1, par2);
        this.drawCenteredString(this.fontRendererObj, this.flatWorldTitle, this.width / 2, 8, 16777215);
        int var4 = this.width / 2 - 92 - 16;
        this.drawString(this.fontRendererObj, this.field_146394_i, var4, 32, 16777215);
        this.drawString(
            this.fontRendererObj,
            this.field_146391_r,
            (int)(var4 + 2 + 213 - this.fontRendererObj.getStringWidth(this.field_146391_r)),
            32,
            16777215
        );
        super.drawScreen(par0, par1, par2);
    }

    class Details extends GuiSlot {
        public int field_148228_k = -1;

        public Details() {
            super(
                GuiCreateFlatWorld.this.mc2,
                GuiCreateFlatWorld.this.width,
                GuiCreateFlatWorld.this.height,
                43,
                GuiCreateFlatWorld.this.height - 60,
                24
            );
        }

        private void func_148225_a(int par0, int par1, ItemStack par2) {
            this.func_148226_e(par0 + 1, par1 + 1);
            GlStateManager.enableRescaleNormal();
            if (par2 != null && par2.getItem() != null) {
                RenderHelper.enableGUIStandardItemLighting();
                GuiCreateFlatWorld.this.itemRender.renderItemIntoGUI(par2, par0 + 2, par1 + 2);
                RenderHelper.disableStandardItemLighting();
            }

            GlStateManager.disableRescaleNormal();
        }

        private void func_148226_e(int par0, int par1) {
            this.func_148224_c(par0, par1, 0, 0);
        }

        private void func_148224_c(int par0, int par1, int par2, int par3) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.mc.getTextureManager().bindTexture(Gui.statIcons);
            float var5 = 0.0078125F;
            float var6 = 0.0078125F;
            byte var7 = 18;
            byte var8 = 18;
            Tessellator var9 = Tessellator.getInstance();
            WorldRenderer var10 = var9.getWorldRenderer();
            var10.begin(7, DefaultVertexFormats.POSITION_TEX);
            var10.pos(par0 + 0, par1 + 18, GuiCreateFlatWorld.zLevel)
                .tex((par2 + 0) * 0.0078125F, (par3 + 18) * 0.0078125F)
                .endVertex();
            var10.pos(par0 + 18, par1 + 18, GuiCreateFlatWorld.zLevel)
                .tex((par2 + 18) * 0.0078125F, (par3 + 18) * 0.0078125F)
                .endVertex();
            var10.pos(par0 + 18, par1 + 0, GuiCreateFlatWorld.zLevel)
                .tex((par2 + 18) * 0.0078125F, (par3 + 0) * 0.0078125F)
                .endVertex();
            var10.pos(par0 + 0, par1 + 0, GuiCreateFlatWorld.zLevel)
                .tex((par2 + 0) * 0.0078125F, (par3 + 0) * 0.0078125F)
                .endVertex();
            var9.draw();
        }

        @Override
        protected int getSize() {
            return GuiCreateFlatWorld.this.theFlatGeneratorInfo.getFlatLayers().size();
        }

        @Override
        protected void elementClicked(int par0, boolean par1, int par2, int par3) {
            this.field_148228_k = par0;
            GuiCreateFlatWorld.this.func_146375_g();
        }

        @Override
        protected boolean isSelected(int par0) {
            return par0 == this.field_148228_k;
        }

        @Override
        protected void drawBackground() {
        }

        @Override
        protected void drawSlot(int par0, int par1, int par2, int par3, int par4, int par5) {
            FlatLayerInfo var7 = GuiCreateFlatWorld.this.theFlatGeneratorInfo
                .getFlatLayers()
                .get(GuiCreateFlatWorld.this.theFlatGeneratorInfo.getFlatLayers().size() - par0 - 1);
            IBlockState var8 = var7.getLayerMaterial();
            Block var9 = var8.getBlock();
            Item var10 = Item.getItemFromBlock(var9);
            ItemStack var11 = var9 != Blocks.air && var10 != null
                ? new ItemStack(var10, 1, var9.getMetaFromState(var8))
                : null;
            String var12 = var11 == null ? "Air" : var10.getItemStackDisplayName(var11);
            if (var10 == null) {
                if (var9 == Blocks.water || var9 == Blocks.flowing_water) {
                    var10 = Items.water_bucket;
                } else if (var9 == Blocks.lava || var9 == Blocks.flowing_lava) {
                    var10 = Items.lava_bucket;
                }

                if (var10 != null) {
                    var11 = new ItemStack(var10, 1, var9.getMetaFromState(var8));
                    var12 = var9.getLocalizedName();
                }
            }

            this.func_148225_a(par1, par2, var11);
            GuiCreateFlatWorld.this.fontRendererObj.drawString(var12, par1 + 18 + 5, par2 + 3, 16777215);
            String var13;
            if (par0 == 0) {
                var13 = I18n.format("createWorld.customize.flat.layer.top", var7.getLayerCount());
            } else if (par0 == GuiCreateFlatWorld.this.theFlatGeneratorInfo.getFlatLayers().size() - 1) {
                var13 = I18n.format("createWorld.customize.flat.layer.bottom", var7.getLayerCount());
            } else {
                var13 = I18n.format("createWorld.customize.flat.layer", var7.getLayerCount());
            }

            GuiCreateFlatWorld.this.fontRendererObj
                .drawString(
                    var13,
                    par1 + 2 + 213 - GuiCreateFlatWorld.this.fontRendererObj.getStringWidth(var13),
                    par2 + 3,
                    16777215
                );
        }

        @Override
        protected int getScrollBarX() {
            return this.width - 70;
        }
    }
}
