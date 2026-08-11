package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.RandomUtils;
import org.lwjgl.opengl.GL11;

public class C174 extends GuiScreen {
    private final C148 f1031 = new C326(250, 1.0);
    private final C358 f1032 = new C358(40.0F, 40.0F);
    private final C20 f1033 = new C20();
    private float f1034 = 400.0F;
    private float f1035 = 300.0F;
    public boolean typing;
    private HashMap<C16, ArrayList<C147>> f1036;
    private Color f1037 = Color.BLACK;
    private Color f1038 = Color.BLACK;
    private final List<C147> f1039 = new ArrayList<>();
    private final List<String> f1040 = new ArrayList<>();
    private String f1041;

    @Override
    public void onDrag(int par0, int par1) {
        boolean var3 = C361.INSTANCE.getSideGui().isFocused();
        int var4 = var3 ? 0 : par0;
        int var5 = var3 ? 0 : par1;
        this.f1032.onDraw(var4, var5);
        C361.INSTANCE.getSideGui().onDrag(par0, par1);
    }

    @Override
    public void initGui() {
        this.f1031.setDirection(C155.FORWARDS);
        this.f1034 = 500.0F;
        this.f1035 = 350.0F;
        if (this.f1036 != null) {
            this.f1036.forEach((par0, par1) -> par1.forEach(C147::initGui));
        }

        this.f1033.initGui();
        C361.INSTANCE.getSideGui().initGui();
    }

    public void bloom() {
        float var1 = this.f1032.getX();
        float var2 = this.f1032.getY();
        if (!this.f1031.isDone()) {
            var1 -= this.width + this.f1034 / 2.0F;
            var1 += (this.width + this.f1034 / 2.0F) * this.f1031.getOutput().floatValue();
        }

        Gui.drawRect2(var1, var2, this.f1034, this.f1035, new Color(20, 20, 20).getRGB());
    }

    @Override
    protected void keyTyped(char par0, int par1) {
        if (par1 == 1) {
            if (C361.INSTANCE.getSearchBar().isFocused()) {
                C361.INSTANCE.getSearchBar().getSearchField().setText("");
                C361.INSTANCE.getSearchBar().getSearchField().setFocused(false);
                return;
            }

            if (C361.INSTANCE.getSideGui().isFocused()) {
                C361.INSTANCE.getSideGui().setFocused(false);
                return;
            }

            this.f1031.setDirection(C155.BACKWARDS);
        }

        this.f1033.keyTyped(par0, par1);
        C361.INSTANCE.getSideGui().keyTyped(par0, par1);
        C361.INSTANCE.getSearchBar().keyTyped(par0, par1);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        if (!C344.reloadModules && this.f1036 != null) {
            this.typing = this.f1033.typing
                || C361.INSTANCE.getSideGui().isFocused() && C361.INSTANCE.getSideGui().isTyping()
                || C361.INSTANCE.getSearchBar().isTyping();
            if (C454.walk.isEnabled() && !this.typing) {
                C232.updateStates();
            }

            boolean var23 = C361.INSTANCE.getSideGui().isFocused();
            int var24 = var23 ? 0 : par0;
            int var25 = var23 ? 0 : par1;
            float var26 = this.f1032.getX();
            float var28 = this.f1032.getY();
            if (!this.f1031.isDone()) {
                var26 -= this.width + this.f1034 / 2.0F;
                var26 += (this.width + this.f1034 / 2.0F) * this.f1031.getOutput().floatValue();
            } else if (this.f1031.getDirection().equals(C155.BACKWARDS)) {
                mc.displayGuiScreen(null);
                return;
            }

            this.f1034 = 475.0F;
            this.f1035 = 300.0F;
            Gui.drawRect2(var26, var28, this.f1034, this.f1035, new Color(27, 27, 27).getRGB());
            Gui.drawRect2(var26, var28, 90.0, this.f1035, new Color(39, 39, 39).getRGB());
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GL11.glEnable(3042);
            mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/modernlogo.png"));
            Gui.drawModalRectWithCustomSizedTexture(var26 + 5.0F, var28 + 5.0F, 0.0F, 0.0F, 20.5F, 20.5F, 20.5F, 20.5F);
            C150.tenacityBoldFont22.drawString("Tenacity", var26 + 33.0F, var28 + 7.0F, -1);
            C150.tenacityFont16
                .drawCenteredString(
                    "5.12.6",
                    var26 + 31.0F + C150.tenacityBoldFont22.getStringWidth("Tenacity") / 2.0F,
                    var28 + 19.0F,
                    -1
                );
            boolean var29 = C361.INSTANCE.getSearchBar().isFocused();
            float var30 = 37.5F;
            Gui.drawRect2(var26 + 5.0F, var28 + 31.0F, 80.0, 0.5, new Color(110, 110, 110).getRGB());
            Gui.drawRect2(
                var26 + 5.0F, var28 + this.f1035 - (var30 + 3.0F), 80.0, 0.5, new Color(110, 110, 110).getRGB()
            );
            if (C361.INSTANCE.getDiscordAccount() != null) {
                C66 var11 = C361.INSTANCE.getDiscordAccount();
                float var12 = 20.0F;
                float var13 = 90.0F;
                boolean var14 = C427.isHovering(var26, var28 + this.f1035 - var30, var13, var30, var24, var25);
                if (var11.discordBanner != null) {
                    float var15 = 50.0F + (var14 ? 120 : 0);
                    mc.getTextureManager().bindTexture(var11.discordBanner);
                    GlStateManager.color(1.0F, 1.0F, 1.0F, var15 / 255.0F);
                    GL11.glEnable(3042);
                    Gui.drawModalRectWithCustomSizedTexture(
                        var26, var28 + this.f1035 - var30, 0.0F, 0.0F, var13, var30, var13, var30
                    );
                } else {
                    String var35 = "ff" + var11.bannerColor;
                    int var16 = (int)Long.parseLong(var35, 16);
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    float var17 = var14 ? 170.0F : 0.0F;
                    Gui.drawRect2(
                        var26, var28 + this.f1035 - var30, var13, var30, C132.applyOpacity(var16, var17 / 255.0F)
                    );
                }

                mc.getTextureManager().bindTexture(var11.discordAvatar);
                C441.drawRoundTextured(var26 + 5.0F, var28 + this.f1035 - (var12 + 15.0F), var12, var12, 10.0F, 1.0F);
                String var36 = C361.INSTANCE.getIntentAccount().discord_tag;
                float var39 = var28 + this.f1035 - (var12 - 9.0F);
                C150.tenacityBoldFont18.drawString(var36.substring(0, var36.indexOf("#")), var26 + 5.0F, var39, -1);
                Color var42 = var14 ? C132.tripleColor(175) : Color.WHITE;
                if (var36.length() - 4 > 13) {
                    C150.tenacityFont14
                        .drawString(
                            var36.substring(var36.indexOf("#")),
                            var26
                                + 5.0F
                                + C150.tenacityBoldFont18.getStringWidth(var36.substring(0, var36.indexOf("#")))
                                - C150.tenacityFont14.getStringWidth(var36.substring(var36.indexOf("#"))),
                            var39 - 6.0F,
                            var42
                        );
                } else {
                    C150.tenacityFont14
                        .drawString(
                            var36.substring(var36.indexOf("#")),
                            var26
                                + 5.0F
                                + C150.tenacityBoldFont18.getStringWidth(var36.substring(0, var36.indexOf("#"))),
                            var39 + 2.0F,
                            var42
                        );
                }
            }

            float var31 = var30 + 3.0F + 33.0F;
            C454 var32 = C361.INSTANCE.getModuleCollection().getModule(C454.class);
            float var33 = (this.f1035 - var31) / C16.values().length;
            float var34 = 0.0F;

            for (C16 var18 : C16.values()) {
                float var19 = var28 + 33.0F + var34;
                boolean var20 = C427.isHovering(var26, var19 + 8.0F, 90.0F, var33 - 16.0F, var24, var25);
                Color var21 = var20 ? C132.tripleColor(110).brighter() : C132.tripleColor(110);
                Color var22 = var32.getActiveCategory() == var18 ? Color.WHITE : var21;
                if (!var29 && var32.getActiveCategory() == var18) {
                    Gui.drawRect2(var26, var19, 90.0, var33, new Color(27, 27, 27).getRGB());
                }

                C335.resetColor();
                tenacityBoldFont22.drawString(
                    var18.name, var26 + 8.0F, var19 + tenacityFont22.getMiddleOfBox(var33), var22.getRGB()
                );
                C335.resetColor();
                var34 += var33;
            }

            this.f1033.currentCat = var29 ? null : var32.getActiveCategory();
            this.f1033.moduleRects = this.getModuleRects(var32.getActiveCategory());
            this.f1033.x = var26;
            this.f1033.y = var28;
            this.f1033.rectHeight = this.f1035;
            this.f1033.rectWidth = this.f1034;
            C417.initStencilToWrite();
            Gui.drawRect2(var26, var28, this.f1034, this.f1035, -1);
            C417.readStencilBuffer(1);
            this.f1033.drawScreen(var24, var25);
            C417.uninitStencilBuffer();
            this.f1033.drawTooltips(var24, var25);
            C165 var38 = C361.INSTANCE.getSideGui();
            var38.getOpenAnimation().setDirection(this.f1031.getDirection());
            var38.drawScreen(par0, par1);
            C4 var41 = C361.INSTANCE.getSearchBar();
            var41.setAlpha(
                this.f1031.getOutput().floatValue() * (1.0F - var38.getClickAnimation().getOutput().floatValue())
            );
            var41.drawScreen(var24, var25);
        } else {
            if (this.f1036 == null) {
                this.f1036 = new HashMap<>();
            } else {
                this.f1036.clear();
            }

            for (C16 var7 : C16.values()) {
                ArrayList var8 = new ArrayList();

                for (C73 var10 : C361.INSTANCE.getModuleCollection().getModulesInCategory(var7)) {
                    var8.add(new C147(var10));
                }

                this.f1036.put(var7, var8);
            }

            this.f1036.forEach((par0x, par1x) -> par1x.forEach(C147::initGui));
            C344.reloadModules = false;
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) {
        if (!C361.INSTANCE.getSideGui().isFocused()) {
            this.f1032
                .onClick(
                    par0,
                    par1,
                    par2,
                    C427.isHovering(this.f1032.getX(), this.f1032.getY(), this.f1034, 10.0F, par0, par1)
                );
            float var4 = 90.0F;
            float var5 = 37.5F;
            C454 var6 = C361.INSTANCE.getModuleCollection().getModule(C454.class);
            if (C427.isHovering(this.f1032.getX(), this.f1032.getY() + this.f1035 - var5, var4, var5, par0, par1)) {
                if (RandomUtils.nextBoolean()) {
                    C253.openLink("https://www.youtube.com/channel/UC2tPaPIMGeDETMTr1FQuMSA?sub_confirmation=1");
                } else {
                    C253.openLink("https://www.youtube.com/channel/UCC5eswf_s4GMyH4W-K0RUuA?sub_confirmation=1");
                }
            }

            int var7 = 0;
            float var8 = var5 + 3.0F + 33.0F;
            float var9 = (this.f1035 - var8) / C16.values().length;

            for (C16 var13 : C16.values()) {
                float var14 = this.f1032.getY() + 33.0F + var7;
                boolean var15 = C427.isHovering(this.f1032.getX(), var14 + 8.0F, 90.0F, var9 - 16.0F, par0, par1);
                if (var15) {
                    var6.setActiveCategory(var13);
                }

                var7 = (int)(var7 + var9);
            }

            this.f1033.mouseClicked(par0, par1, par2);
            C361.INSTANCE.getSearchBar().mouseClicked(par0, par1, par2);
        }

        C361.INSTANCE.getSideGui().mouseClicked(par0, par1, par2);
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        if (!C361.INSTANCE.getSideGui().isFocused()) {
            this.f1032.onRelease(par2);
            this.f1033.mouseReleased(par0, par1, par2);
        }

        C361.INSTANCE.getSideGui().mouseReleased(par0, par1, par2);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    public List<C147> getModuleRects(C16 par0) {
        if (!C361.INSTANCE.getSearchBar().isFocused()) {
            return this.f1036.get(par0);
        }

        String var2 = C361.INSTANCE.getSearchBar().getSearchField().getText();
        if (var2.equals(this.f1041)) {
            return this.f1039;
        }

        this.f1041 = var2;
        List var3 = this.f1036.values().stream().flatMap(Collection::stream).collect(Collectors.toList());
        this.f1039.clear();
        var3.forEach(par1 -> {
            this.f1040.clear();
            C73 var3x = par1.module;
            this.f1040.add(var3x.getName());
            this.f1040.add(var3x.getCategory().name);
            if (!var3x.getAuthor().isEmpty()) {
                this.f1040.add(var3x.getAuthor());
            }

            for (C41 var5 : var3x.getSettingsList()) {
                this.f1040.add(var5.name);
            }

            par1.setSearchScore(FuzzySearch.extractOne(var2, this.f1040).getScore());
        });
        this.f1039
            .addAll(
                var3.stream()
                    .filter(par0x -> par0x.getSearchScore() > 60)
                    .sorted(Comparator.comparingInt(C147::getSearchScore).reversed())
                    .collect(Collectors.toList())
            );
        return this.f1039;
    }
}
