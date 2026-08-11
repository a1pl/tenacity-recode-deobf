package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.gen.ChunkProviderSettings;
import org.lwjglx.input.Keyboard;

public class GuiScreenCustomizePresets extends GuiScreen {
    private static final List<GuiScreenCustomizePresets.Info> field_175310_f = Lists.newArrayList();
    private GuiScreenCustomizePresets.ListPreset field_175311_g;
    private GuiButton field_175316_h;
    private GuiTextField field_175317_i;
    private GuiCustomizeWorldScreen field_175314_r;
    protected String field_175315_a = "Customize World Presets";
    private String field_175313_s;
    private String field_175312_t;

    public GuiScreenCustomizePresets(GuiCustomizeWorldScreen par0) {
        this.field_175314_r = par0;
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        Keyboard.enableRepeatEvents(true);
        this.field_175315_a = I18n.format("createWorld.customize.custom.presets.title");
        this.field_175313_s = I18n.format("createWorld.customize.presets.share");
        this.field_175312_t = I18n.format("createWorld.customize.presets.list");
        this.field_175317_i = new GuiTextField(2, this.fontRendererObj, 50, 40, this.width - 100, 20);
        this.field_175311_g = new GuiScreenCustomizePresets.ListPreset();
        this.field_175317_i.setMaxStringLength(2000);
        this.field_175317_i.setText(this.field_175314_r.func_175323_a());
        this.buttonList
            .add(
                this.field_175316_h = new GuiButton(
                    0,
                    this.width / 2 - 102,
                    this.height - 27,
                    100,
                    20,
                    I18n.format("createWorld.customize.presets.select")
                )
            );
        this.buttonList.add(new GuiButton(1, this.width / 2 + 3, this.height - 27, 100, 20, I18n.format("gui.cancel")));
        this.func_175304_a();
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        this.field_175311_g.handleMouseInput();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        this.field_175317_i.mouseClicked(par0, par1, par2);
        super.mouseClicked(par0, par1, par2);
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        if (!this.field_175317_i.textboxKeyTyped(par0, par1)) {
            super.keyTyped(par0, par1);
        }
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        switch (par0.id) {
            case 0:
                this.field_175314_r.func_175324_a(this.field_175317_i.getText());
                this.mc2.displayGuiScreen(this.field_175314_r);
                break;
            case 1:
                this.mc2.displayGuiScreen(this.field_175314_r);
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.field_175311_g.drawScreen(par0, par1, par2);
        this.drawCenteredString(this.fontRendererObj, this.field_175315_a, this.width / 2, 8, 16777215);
        this.drawString(this.fontRendererObj, this.field_175313_s, 50, 30, 10526880);
        this.drawString(this.fontRendererObj, this.field_175312_t, 50, 70, 10526880);
        this.field_175317_i.drawTextBox();
        super.drawScreen(par0, par1, par2);
    }

    @Override
    public void updateScreen() {
        this.field_175317_i.updateCursorCounter();
        super.updateScreen();
    }

    public void func_175304_a() {
        this.field_175316_h.enabled = this.func_175305_g();
    }

    private boolean func_175305_g() {
        return this.field_175311_g.field_178053_u > -1 && this.field_175311_g.field_178053_u < field_175310_f.size()
            || this.field_175317_i.getText().length() > 1;
    }

    static {
        ChunkProviderSettings.Factory var0 = ChunkProviderSettings.Factory.jsonToFactory(
            "{ \"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":5000.0, \"mainNoiseScaleY\":1000.0, \"mainNoiseScaleZ\":5000.0, \"baseSize\":8.5, \"stretchY\":8.0, \"biomeDepthWeight\":2.0, \"biomeDepthOffset\":0.5, \"biomeScaleWeight\":2.0, \"biomeScaleOffset\":0.375, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":255 }"
        );
        ResourceLocation var1 = new ResourceLocation("textures/gui/presets/water.png");
        field_175310_f.add(
            new GuiScreenCustomizePresets.Info(
                I18n.format("createWorld.customize.custom.preset.waterWorld"), var1, var0
            )
        );
        var0 = ChunkProviderSettings.Factory.jsonToFactory(
            "{\"coordinateScale\":3000.0, \"heightScale\":6000.0, \"upperLimitScale\":250.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":80.0, \"mainNoiseScaleY\":160.0, \"mainNoiseScaleZ\":80.0, \"baseSize\":8.5, \"stretchY\":10.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":63 }"
        );
        var1 = new ResourceLocation("textures/gui/presets/isles.png");
        field_175310_f.add(
            new GuiScreenCustomizePresets.Info(I18n.format("createWorld.customize.custom.preset.isleLand"), var1, var0)
        );
        var0 = ChunkProviderSettings.Factory.jsonToFactory(
            "{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":5000.0, \"mainNoiseScaleY\":1000.0, \"mainNoiseScaleZ\":5000.0, \"baseSize\":8.5, \"stretchY\":5.0, \"biomeDepthWeight\":2.0, \"biomeDepthOffset\":1.0, \"biomeScaleWeight\":4.0, \"biomeScaleOffset\":1.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":63 }"
        );
        var1 = new ResourceLocation("textures/gui/presets/delight.png");
        field_175310_f.add(
            new GuiScreenCustomizePresets.Info(
                I18n.format("createWorld.customize.custom.preset.caveDelight"), var1, var0
            )
        );
        var0 = ChunkProviderSettings.Factory.jsonToFactory(
            "{\"coordinateScale\":738.41864, \"heightScale\":157.69133, \"upperLimitScale\":801.4267, \"lowerLimitScale\":1254.1643, \"depthNoiseScaleX\":374.93652, \"depthNoiseScaleZ\":288.65228, \"depthNoiseScaleExponent\":1.2092624, \"mainNoiseScaleX\":1355.9908, \"mainNoiseScaleY\":745.5343, \"mainNoiseScaleZ\":1183.464, \"baseSize\":1.8758626, \"stretchY\":1.7137525, \"biomeDepthWeight\":1.7553768, \"biomeDepthOffset\":3.4701107, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":2.535211, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":63 }"
        );
        var1 = new ResourceLocation("textures/gui/presets/madness.png");
        field_175310_f.add(
            new GuiScreenCustomizePresets.Info(I18n.format("createWorld.customize.custom.preset.mountains"), var1, var0)
        );
        var0 = ChunkProviderSettings.Factory.jsonToFactory(
            "{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":1000.0, \"mainNoiseScaleY\":3000.0, \"mainNoiseScaleZ\":1000.0, \"baseSize\":8.5, \"stretchY\":10.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":20 }"
        );
        var1 = new ResourceLocation("textures/gui/presets/drought.png");
        field_175310_f.add(
            new GuiScreenCustomizePresets.Info(I18n.format("createWorld.customize.custom.preset.drought"), var1, var0)
        );
        var0 = ChunkProviderSettings.Factory.jsonToFactory(
            "{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":2.0, \"lowerLimitScale\":64.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":80.0, \"mainNoiseScaleY\":160.0, \"mainNoiseScaleZ\":80.0, \"baseSize\":8.5, \"stretchY\":12.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":6 }"
        );
        var1 = new ResourceLocation("textures/gui/presets/chaos.png");
        field_175310_f.add(
            new GuiScreenCustomizePresets.Info(I18n.format("createWorld.customize.custom.preset.caveChaos"), var1, var0)
        );
        var0 = ChunkProviderSettings.Factory.jsonToFactory(
            "{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":80.0, \"mainNoiseScaleY\":160.0, \"mainNoiseScaleZ\":80.0, \"baseSize\":8.5, \"stretchY\":12.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":true, \"seaLevel\":40 }"
        );
        var1 = new ResourceLocation("textures/gui/presets/luck.png");
        field_175310_f.add(
            new GuiScreenCustomizePresets.Info(I18n.format("createWorld.customize.custom.preset.goodLuck"), var1, var0)
        );
    }

    static class Info {
        public String field_178955_a;
        public ResourceLocation field_178953_b;
        public ChunkProviderSettings.Factory field_178954_c;

        public Info(String par0, ResourceLocation par1, ChunkProviderSettings.Factory par2) {
            this.field_178955_a = par0;
            this.field_178953_b = par1;
            this.field_178954_c = par2;
        }
    }

    class ListPreset extends GuiSlot {
        public int field_178053_u = -1;

        public ListPreset() {
            super(
                GuiScreenCustomizePresets.this.mc2,
                GuiScreenCustomizePresets.this.width,
                GuiScreenCustomizePresets.this.height,
                80,
                GuiScreenCustomizePresets.this.height - 32,
                38
            );
        }

        @Override
        protected int getSize() {
            return GuiScreenCustomizePresets.field_175310_f.size();
        }

        @Override
        protected void elementClicked(int par0, boolean par1, int par2, int par3) {
            this.field_178053_u = par0;
            GuiScreenCustomizePresets.this.func_175304_a();
            GuiScreenCustomizePresets.this.field_175317_i
                .setText(
                    GuiScreenCustomizePresets.field_175310_f
                            .get(GuiScreenCustomizePresets.this.field_175311_g.field_178053_u)
                        .field_178954_c
                        .toString()
                );
        }

        @Override
        protected boolean isSelected(int par0) {
            return par0 == this.field_178053_u;
        }

        @Override
        protected void drawBackground() {
        }

        private void func_178051_a(int par0, int par1, ResourceLocation par2) {
            int var4 = par0 + 5;
            GuiScreenCustomizePresets.this.drawHorizontalLine(var4 - 1, var4 + 32, par1 - 1, -2039584);
            GuiScreenCustomizePresets.this.drawHorizontalLine(var4 - 1, var4 + 32, par1 + 32, -6250336);
            GuiScreenCustomizePresets.this.drawVerticalLine(var4 - 1, par1 - 1, par1 + 32, -2039584);
            GuiScreenCustomizePresets.this.drawVerticalLine(var4 + 32, par1 - 1, par1 + 32, -6250336);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.mc.getTextureManager().bindTexture(par2);
            byte var5 = 32;
            byte var6 = 32;
            Tessellator var7 = Tessellator.getInstance();
            WorldRenderer var8 = var7.getWorldRenderer();
            var8.begin(7, DefaultVertexFormats.POSITION_TEX);
            var8.pos(var4 + 0, par1 + 32, 0.0).tex(0.0, 1.0).endVertex();
            var8.pos(var4 + 32, par1 + 32, 0.0).tex(1.0, 1.0).endVertex();
            var8.pos(var4 + 32, par1 + 0, 0.0).tex(1.0, 0.0).endVertex();
            var8.pos(var4 + 0, par1 + 0, 0.0).tex(0.0, 0.0).endVertex();
            var7.draw();
        }

        @Override
        protected void drawSlot(int par0, int par1, int par2, int par3, int par4, int par5) {
            GuiScreenCustomizePresets.Info var7 = GuiScreenCustomizePresets.field_175310_f.get(par0);
            this.func_178051_a(par1, par2, var7.field_178953_b);
            GuiScreenCustomizePresets.this.fontRendererObj
                .drawString(var7.field_178955_a, par1 + 32 + 10, par2 + 14, 16777215);
        }
    }
}
